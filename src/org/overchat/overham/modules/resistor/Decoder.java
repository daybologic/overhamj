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
	public Float valueFromCode(final ColorCode code) throws IllegalResistorException {
//	my ($objTypeExpect, $objTypeActual);
		Float ohmValue = new Float(0);
		Integer multiplierPos = new Integer(0); // Position of the multiplier band (relative to zero)

		int bandCount = code.bandCount(); // How many colored bands on the resistor body
		//$self->logger->trace('Trying to determine value from code ' . $code->toString);

		if (3 == bandCount) { // 4 band resistor
			multiplierPos = 2;
		} else if (4 == bandCount) { // 5 band resistor
			multiplierPos = 3;
		} else {
			throw new IllegalResistorException(
				"4 or 5 band resistors supported, with no tolerance band, but got " + bandCount
			);
		}

		for (int pos = 0; pos < bandCount; pos++) {
			Color color = code.getColor(pos);
			if (color != null) {
//				$self->logger->trace('the color is ' . $color->toString);
			} else {
//				$self->logger->warn('skipped undef color at pos ' . $pos);
				continue;
			}

			if (0 == pos) { // First band
				if (4 == bandCount) {
					ohmValue = (float) (color.ordinal() * 100);
				} else if (3 == bandCount) {
					ohmValue = (float) (color.ordinal() * 10);
				}
			}

			if (1 == pos) { // Second band
				if (4 == bandCount) {
					ohmValue += (10 * color.ordinal());
				} else if (3 == bandCount) {
					ohmValue += color.ordinal();
				}
			}

			if (2 == pos) { // Third band
				if (3 == bandCount) { // Four bands?
					if (color.ordinal() >= Color.SILVER.ordinal()) {
						if (Color.GOLD == color) {
							ohmValue /= 10;
//							$self->logger->debug('Divided by ten for GOLD');
						} else {
							ohmValue /= 100;
//							$self->logger->debug('Divided by one-hundred for SILVER');
						}
					} else {
						for (int i = 0; i < color.ordinal(); i++) {
							ohmValue *= 10;
						}
					}
				} else if (4 == bandCount) { // Five bands?
					ohmValue += color.ordinal();
				}
			}

			if (3 == pos) { // Forth band
				if (Color.SILVER == color) {
					if (Color.GOLD == color) {
						ohmValue /= 10;
//						warn 'Divided by ten for GOLD';
					} else {
						ohmValue /= 100;
//						warn 'Divided by one-hundred for SILVER';
					}
				} else {
					for (int i = 0; i < color.ordinal(); i++) {
						ohmValue *= 10;
					}
				}
			}

//			$self->logger->debug('value modified to ' . $ohmValue . ' for color value ' . $color->value . ' pos ' . $pos . ' with bandCount ' . $bandCount);
		}

		return ohmValue;
	}
}