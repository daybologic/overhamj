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
