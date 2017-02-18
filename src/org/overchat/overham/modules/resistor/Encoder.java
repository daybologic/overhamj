package org.overchat.overham.modules.resistor;

/**
 * Encoding of resistor color codes.
 * This class is used to convert a resistance value in
 * Ohms to a three or four color-banded resistor.
 * 
 * CAVEATS
 * Tolerance bands are not supported.
 * PPM bands are not supported
 * Conversion from resistance to a five band resistor is not supported
 */

public class Encoder {

	public ColorCode encode(Integer ohms) {
		ColorCode colorCode = new ColorCode(3);
		return colorCode;
	}

}





=cut

package Ham::Converter::Resistor;
use Moose;
use Math::Round qw(:all);
use Ham::Resistor::Color;
use Ham::Resistor::ColorCode;
use Carp;
use Data::Dumper;

use strict;
use warnings;

extends 'Ham::Base';

=head2 ATTRIBUTES

None

=cut

# These values represent the minimum and maximum values in Ohms,
# over which the class will not handle.  These are for internal use only.
has '__minValue' => (isa => 'Num', is => 'ro', default => 0.1);
has '__maxValue' => (isa => 'Num', is => 'ro', default => 100_000_000);

=head2 METHODS

=item C<codeFromValue>

This method takes a resistance in decimal Ohms (may be floating point)
and returns the nearest matching resistor color code sequence in the form of
a C<Ham::Resistor::ColorCode> object, whch may be further interrogated according
to documentation for that object.

=cut

sub codeFromValue {
	my ($self, $ohms) = @_;
	my ($rounded, $mult, @digits) = (0, 0);
	my $colorCode = Ham::Resistor::ColorCode->new(owner => $self);

	if ($ohms) {
		my $limitBreach = 0;

		if ($ohms < $self->__minValue) {
			$ohms = $self->__minValue;
			$limitBreach++;
		} elsif ($ohms > $self->__maxValue) {
			$ohms = $self->__minValue;
			$limitBreach++;
		}

		$self->logger->warning('Resistance limited to %.2f Ohms', $ohms) if ($limitBreach);
	} else {
		$self->logger->warning('A zero value resistor is not a resistor, and the returned code is not legal');
	}

	@digits = split(m//, $ohms);

	while ($ohms >= 100) {
		$ohms /= 10;
		$mult++;

		if($ohms < 100 && round($ohms) != $ohms) {
			$ohms = round($ohms);
			$rounded = 1;
		}
	}

	# GOLD or SILVER third digit
	if ($ohms) {
		if ($ohms < 1) {
			 $ohms *= 100;
			 $mult = $Ham::Resistor::Color::GOLD;
		} elsif ($ohms < 10) {
			 $ohms *= 10;
			 $mult = $Ham::Resistor::Color::SILVER;
		}
	}

	@digits = split(m//, $ohms);
	if(length($ohms) < 2) {
		$ohms = '0' . $ohms;
	}

	$colorCode->setColor(0, Ham::Resistor::Color->new(owner => $self, value => $digits[0]));
	$colorCode->setColor(1, Ham::Resistor::Color->new(owner => $self, value => $digits[1] || 0));
	$colorCode->setColor(2, Ham::Resistor::Color->new(owner => $self, value => $mult));

	return $colorCode;
}

=item C<valueFromCode>

Returns a value of resistance in Ohms, given a C<Ham::Resistor::ColorCode> object.

The figure is not rounded in any way because this is similar in every way to a human
interpretation of the meaning of the bands.

C<Ham::Resistor::ColorCode::validate> is called on the supplied object, so you must
be prepared to handle an exception, should it be likely that the resistor bands are
not legal.

The value returned should be considered decimal (floating point).
=cut

sub valueFromCode {
	my ($self, $code) = @_;
	my ($objTypeExpect, $objTypeActual);
	my $ohmValue = 0;
	my $bandCount = 0; # How many colored bands on the resistor body
	my $multiplierPos; # Position of the multiplier band (relative to zero)

	Ham::Resistor::ColorCode::validate($self, $code);
	$bandCount = $code->bandCount();
	$self->logger->trace('Trying to determine value from code ' . $code->toString);

	if (3 == $bandCount) { # 4 band resistor
		$multiplierPos = 2;
	} elsif (4 == $bandCount) { # 5 band resistor
		$multiplierPos = 3;
	} else {
		$self->die('4 or 5 band resistors supported, with no tolerance band, but got ' . $bandCount);
	}

	for (my $pos = 0; $pos < $bandCount; $pos++) {
		my $color = $code->colors->[$pos];
		if (defined($color)) {
			$self->logger->trace('the color is ' . $color->toString);
		} else {
			$self->logger->warn('skipped undef color at pos ' . $pos);
			next;
		}

		if (0 == $pos) { # First band
			if (4 == $bandCount) {
				$ohmValue = $color->value * 100
			} elsif (3 == $bandCount) {
				$ohmValue = $color->value * 10;
			}
		}

		if (1 == $pos) { # Second band
			if (4 == $bandCount) {
				$ohmValue += (10 * $color->value);
			} elsif (3 == $bandCount) {
				$ohmValue += $color->value
			}
		}

		if (2 == $pos) { # Third band
			if (3 == $bandCount) { # Four bands?
				if ($color->value >= $Ham::Resistor::Color::SILVER) {
					if ($Ham::Resistor::Color::GOLD == $color->value) {
						$ohmValue /= 10;
						$self->logger->debug('Divided by ten for GOLD');
					} else {
						$ohmValue /= 100;
						$self->logger->debug('Divided by one-hundred for SILVER');
					}
				} else {
					for (my $i = 0; $i < $color->value; $i++) {
						$ohmValue .= '0';
					}
				}
			} elsif (4 == $bandCount) { # Five bands?
				$ohmValue += $color->value
			}
		}

		if (3 == $pos) { # Forth band
			if ($Ham::Resistor::Color::SILVER == $color->value) {
				if ($Ham::Resistor::Color::GOLD == $color->value) {
					$ohmValue /= 10;
					warn 'Divided by ten for GOLD';
				} else {
					$ohmValue /= 100;
					warn 'Divided by one-hundred for SILVER';
				}
			} else {
				for (my $i = 0; $i < $color->value; $i++) {
					$ohmValue .= '0';
				}
			}
		}

		$self->logger->debug('value modified to ' . $ohmValue . ' for color value ' . $color->value . ' pos ' . $pos . ' with bandCount ' . $bandCount);
	}

	return $ohmValue;
}

=back

=cut

1;
