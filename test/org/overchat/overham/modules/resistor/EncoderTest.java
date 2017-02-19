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
		Float ohms = new Float(850);
		ColorCode actual = this.sut.codeFromValue(ohms);
		ColorCode expect = new ColorCode(3);

		expect.setColor(0, Color.GREY);
		expect.setColor(1, Color.GREEN);
		expect.setColor(2, Color.BROWN);

		assertEquals(expect, actual);
	}
	
	@Test
	public void test2() {
		Float ohms = new Float(44);
		ColorCode actual = this.sut.codeFromValue(ohms);
		ColorCode expect = new ColorCode(3);

		expect.setColor(0, Color.YELLOW);
		expect.setColor(1, Color.YELLOW);
		expect.setColor(2, Color.BLACK);

		assertEquals(expect, actual);
	}

	@Test
	public void test3() {
		Float ohms = new Float(92000);
		ColorCode actual = this.sut.codeFromValue(ohms);
		ColorCode expect = new ColorCode(3);

		expect.setColor(0, Color.WHITE);
		expect.setColor(1, Color.RED);
		expect.setColor(2, Color.ORANGE);

		assertEquals(expect, actual);
	}

	@Test
	public void test4() {
		Float ohms = new Float(10000000);
		ColorCode actual = this.sut.codeFromValue(ohms);
		ColorCode expect = new ColorCode(3);

		expect.setColor(0, Color.BROWN);
		expect.setColor(1, Color.BLACK);
		expect.setColor(2, Color.BLUE);

		assertEquals(expect, actual);
	}

	@Test
	public void test5() {
		Float ohms = new Float(7400000);
		ColorCode actual = this.sut.codeFromValue(ohms);
		ColorCode expect = new ColorCode(3);

		expect.setColor(0, Color.VIOLET);
		expect.setColor(1, Color.YELLOW);
		expect.setColor(2, Color.GREEN);

		assertEquals(expect, actual);
	}
}
