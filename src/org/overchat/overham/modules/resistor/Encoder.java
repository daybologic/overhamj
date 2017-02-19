/*
 * OverHam; An object-orientated ham radio math and tool library
 * Copyright (c) 2015-2017, Duncan Ross Palmer (2E0EOL),
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *     * Redistributions of source code must retain the above copyright notice,
 *       this list of conditions and the following disclaimer.
 *
 *     * Redistributions in binary form must reproduce the above copyright
 *       notice, this list of conditions and the following disclaimer in the
 *       documentation and/or other materials provided with the distribution.
 *
 *     * Neither the name of the Daybo Logic nor the names of its contributors
 *       may be used to endorse or promote products derived from this software
 *       without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 */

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
		//Boolean rounded = false;
		Color mult = Color.BLACK;
		ColorCode colorCode = new ColorCode(3);
		String digits = new String();

		if (ohms > 0) {
			//int limitBreach = 0;

			if (ohms < MIN_VALUE) {
				ohms = MIN_VALUE;
				//limitBreach++;
			} else if (ohms > MAX_VALUE) {
				ohms = MIN_VALUE;
				//limitBreach++;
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
				//rounded = true;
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

		String digit0Str = digits.substring(0, 1);
		int digit0int = Integer.parseInt(digit0Str);
		colorCode.setColor(0, Color.values()[ digit0int ]);

		String digit1Str = digits.substring(1, 2);
		int digit1Int = Color.BLACK.ordinal();
		if (digit1Str != null) {
			digit1Int = Integer.parseInt(digit1Str);
		}
		colorCode.setColor(1, Color.values()[ digit1Int ]);

		colorCode.setColor(2, mult);

		return colorCode;
	}
}
