package org.overchat.overham.modules.resistor;

/**
 * Returns a value of resistance in Ohms, given a C<Ham::Resistor::ColorCode> object.
 *
 * The figure is not rounded in any way because this is similar in every way to a human
 * interpretation of the meaning of the bands.
 *
 * C<Ham::Resistor::ColorCode::validate> is called on the supplied object, so you must
 * be prepared to handle an exception, should it be likely that the resistor bands are
 * not legal.

 * The value returned should be considered decimal (floating point).
 */
public class Decoder {
	public Float valueFromCode(final ColorCode code) {
//	my ($objTypeExpect, $objTypeActual);
		Float ohmValue = new Float(0);
		//my $bandCount = 0; # How many colored bands on the resistor body
		Integer multiplierPos = new Integer(0); // Position of the multiplier band (relative to zero)

		//Ham::Resistor::ColorCode::validate($self, $code);
		int bandCount = code.bandCount();
		//$self->logger->trace('Trying to determine value from code ' . $code->toString);

		if (3 == bandCount) { // 4 band resistor
			multiplierPos = 2;
		} else if (4 == bandCount) { // 5 band resistor
			multiplierPos = 3;
		} else {
			//$self->die('4 or 5 band resistors supported, with no tolerance band, but got ' . $bandCount);
		}

		for (int pos = 0; pos < bandCount; pos++) {
//			my $color = $code->colors->[$pos];
//			if (defined($color)) {
//				$self->logger->trace('the color is ' . $color->toString);
//			} else {
//				$self->logger->warn('skipped undef color at pos ' . $pos);
//				next;
//			}

//			if (0 == $pos) { # First band
//				if (4 == $bandCount) {
//					$ohmValue = $color->value * 100
//				} elsif (3 == $bandCount) {
//					$ohmValue = $color->value * 10;
//				}
//			}

//			if (1 == $pos) { # Second band
//				if (4 == $bandCount) {
//					$ohmValue += (10 * $color->value);
//				} elsif (3 == $bandCount) {
//					$ohmValue += $color->value
//				}
//			}

//			if (2 == $pos) { # Third band
//				if (3 == $bandCount) { # Four bands?
//					if ($color->value >= $Ham::Resistor::Color::SILVER) {
//						if ($Ham::Resistor::Color::GOLD == $color->value) {
//							$ohmValue /= 10;
//							$self->logger->debug('Divided by ten for GOLD');
//						} else {
//							$ohmValue /= 100;
//							$self->logger->debug('Divided by one-hundred for SILVER');
//						}
//					} else {
//						for (my $i = 0; $i < $color->value; $i++) {
//							$ohmValue .= '0';
//						}
//					}
//				} elsif (4 == $bandCount) { # Five bands?
//					$ohmValue += $color->value
//				}
//			}

//			if (3 == $pos) { # Forth band
//				if ($Ham::Resistor::Color::SILVER == $color->value) {
//					if ($Ham::Resistor::Color::GOLD == $color->value) {
//						$ohmValue /= 10;
//						warn 'Divided by ten for GOLD';
//					} else {
//						$ohmValue /= 100;
//						warn 'Divided by one-hundred for SILVER';
//					}
//				} else {
//					for (my $i = 0; $i < $color->value; $i++) {
//						$ohmValue .= '0';
//					}
//				}
			}

//			$self->logger->debug('value modified to ' . $ohmValue . ' for color value ' . $color->value . ' pos ' . $pos . ' with bandCount ' . $bandCount);
//		}

		return ohmValue;
	}
}