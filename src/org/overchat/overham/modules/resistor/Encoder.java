package org.overchat.overham.modules.resistor;

import java.lang.Math;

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

	/**
	 * The MIN_VALUE is the minimum value in Ohms, under which the class
	 * will not handle.  This is for internal use only.
	 */
	static final float MIN_VALUE = (float) 0.1;

	/**
	 * The MAX_VALUE is the minimum value in Ohms, under which the class
	 * will not handle.  This is for internal use only.
	 */
	static final float MAX_VALUE = 100000000;

	/*
	 * This method takes a resistance in decimal Ohms (may be floating point)
	 * and returns the nearest matching resistor color code sequence in the form of
	 * a ColorCode object, which may be further interrogated according
	 * to documentation for that object.
	 */
	public ColorCode codeFromValue(Float ohms) {
		Boolean rounded = false;
		Color mult;
		ColorCode colorCode = new ColorCode(3);
		String digits = new String();

		if (ohms > 0) {
			int limitBreach = 0;

			if (ohms < MIN_VALUE) {
				ohms = MIN_VALUE;
				limitBreach++;
			} else if (ohms > MAX_VALUE) {
				ohms = MIN_VALUE;
				limitBreach++;
			}

			//$self->logger->warning('Resistance limited to %.2f Ohms', $ohms) if ($limitBreach);
		} else {
			//$self->logger->warning('A zero value resistor is not a resistor, and the returned code is not legal');
		}

		while (ohms >= 100) {
			ohms /= 10;
			mult = Color.values()[mult.ordinal()+1]; // Increment color

			if (ohms < 100 && java.lang.Math.round(ohms.floatValue()) != ohms) {
				ohms = (float)java.lang.Math.round(ohms.floatValue());
				rounded = true;
			}
		}

		//GOLD or SILVER third digit
		if (ohms > 0) {
			if (ohms < 1) {
				ohms *= 100;
				mult = Color.GOLD;
			} else if (ohms < 10) {
				ohms *= 10;
				mult = Color.SILVER;
			}
		}

		digits = ohms.toString();

		String digit0Str = digits.substring(0, 0);
		int digit0int = Integer.parseInt(digit0Str);
		colorCode->setColor(0, Color.values()[ digit0int ]);

		String digit1Str = digits.substring(1, 1);
		int digit1Int = Color.BLACK.ordinal();
		if (digit1Str != null) {
			digit1int = Integer.parseInt(digit1Str);
		}
		colorCode->setColor(1, Color.values()[digit1Int]);

		colorCode->setColor(2, mult);

		return colorCode;
	}
}
