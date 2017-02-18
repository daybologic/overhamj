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
