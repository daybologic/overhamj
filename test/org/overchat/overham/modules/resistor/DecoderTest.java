package org.overchat.overham.modules.resistor;

import static org.junit.Assert.*;

import org.junit.Before;
import org.junit.Test;

public class DecoderTest {

	private Decoder sut;

	@Before
	public void setUp() throws Exception {
		this.sut = new Decoder();
	}

	@Test
	public void test() throws IllegalResistorException {
		final Float expect = new Float(20);
		ColorCode colorCode = new ColorCode(3);
		colorCode.setColor(0, Color.RED);
		colorCode.setColor(1, Color.BLACK);
		colorCode.setColor(2, Color.BLACK);
		final Float actual = this.sut.valueFromCode(colorCode);
		assertEquals(expect, actual);
	}

	@Test
	public void test2() throws IllegalResistorException {
		final Float expect = new Float(65000);
		ColorCode colorCode = new ColorCode(3);
		colorCode.setColor(0, Color.BLUE);
		colorCode.setColor(1, Color.GREEN);
		colorCode.setColor(2, Color.ORANGE);
		final Float actual = this.sut.valueFromCode(colorCode);
		assertEquals(expect, actual);
	}

	@Test
	public void test3() throws IllegalResistorException {
		final Float expect = new Float(310000);
		ColorCode colorCode = new ColorCode(3);
		colorCode.setColor(0, Color.ORANGE);
		colorCode.setColor(1, Color.BROWN);
		colorCode.setColor(2, Color.YELLOW);
		final Float actual = this.sut.valueFromCode(colorCode);
		assertEquals(expect, actual);
	}

	@Test
	public void test4() throws IllegalResistorException {
		final Float expect = new Float(77000000);
		ColorCode colorCode = new ColorCode(3);
		colorCode.setColor(0, Color.VIOLET);
		colorCode.setColor(1, Color.VIOLET);
		colorCode.setColor(2, Color.BLUE);
		final Float actual = this.sut.valueFromCode(colorCode);
		assertEquals(expect, actual);
	}

	@Test
	public void test5() throws IllegalResistorException {
		final Float expect = new Float(75);
		ColorCode colorCode = new ColorCode(3);
		colorCode.setColor(0, Color.VIOLET);
		colorCode.setColor(1, Color.GREEN);
		colorCode.setColor(2, Color.BLACK);
		final Float actual = this.sut.valueFromCode(colorCode);
		assertEquals(expect, actual);
	}

	@Test
	public void test6() throws IllegalResistorException {
		final Float expect = new Float(9.9);
		ColorCode colorCode = new ColorCode(3);
		colorCode.setColor(0, Color.WHITE);
		colorCode.setColor(1, Color.WHITE);
		colorCode.setColor(2, Color.GOLD);
		final Float actual = this.sut.valueFromCode(colorCode);
		assertEquals(expect, actual);
	}

	@Test
	public void test7() throws IllegalResistorException {
		final Float expect = new Float(0.99);
		ColorCode colorCode = new ColorCode(3);
		colorCode.setColor(0, Color.WHITE);
		colorCode.setColor(1, Color.WHITE);
		colorCode.setColor(2, Color.SILVER);
		final Float actual = this.sut.valueFromCode(colorCode);
		assertEquals(expect, actual);
	}
}
