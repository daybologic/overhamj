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
