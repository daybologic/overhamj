/**
 * 
 */
package org.overchat.overham.modules.resistor;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

/**
 * @author duncan.palmer
 *
 */
public class EncoderTest {

	private Encoder sut;
	/**
	 * @throws java.lang.Exception
	 */
	@Before
	public void setUp() throws Exception {
		this.sut = new Encoder();
	}

	@Test
	public void test() {
		//fail("Not yet implemented");
		Float ohms = new Float(850); // GREY GREEN BROWN
		ColorCode actual = this.sut.codeFromValue(ohms);
		ColorCode expect = new ColorCode(3);

		expect.setColor(0, Color.GREY);
		expect.setColor(1, Color.GREEN);
		expect.setColor(2, Color.BROWN);

		assertEquals(expect, actual);
	}
}
