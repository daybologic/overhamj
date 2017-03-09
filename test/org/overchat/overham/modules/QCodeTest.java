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

package org.overchat.overham.modules;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.overchat.overham.modules.qcode.Authority;

/**
 * @author duncan.palmer
 *
 */
public class QCodeTest extends QCode {

	/**
	 * @throws java.lang.Exception
	 */
	@BeforeClass
	public static void setUpBeforeClass() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@AfterClass
	public static void tearDownAfterClass() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@Before
	public void setUp() throws Exception {
	}

	/**
	 * @throws java.lang.Exception
	 */
	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testDetaintAndResolve() {
		assertEquals("SL", detaintAndResolve("QSL")); // Typical
		assertEquals("SL", detaintAndResolve("SL")); // Already done
		assertEquals("SL", detaintAndResolve("qsl")); // Lowercase
		assertEquals("SL", detaintAndResolve("sl")); // LC Already done
		assertEquals("RX", detaintAndResolve("QrX")); // Mixed case
		assertEquals("", detaintAndResolve(null)); // null abuse
		assertEquals("", detaintAndResolve("")); // Empty string
		assertEquals("", detaintAndResolve(" ")); // Spacing Guild
		assertEquals("", detaintAndResolve("xxx")); // LC not Q
		assertEquals("", detaintAndResolve("xxxx")); // LC Too long, not Q
		assertEquals("", detaintAndResolve("XXX")); // Not Q
		assertEquals("", detaintAndResolve("XXXX")); // Too long, not Q
		assertEquals("", detaintAndResolve("QSLX")); // Too long
		assertEquals("", detaintAndResolve("qslx")); // LC Too long
	}

	@Test
	public void testFindCodeAuthority() {
		assertEquals(Authority.ITU, findCodeAuthority("SL"));
		assertEquals(Authority.ICAO, findCodeAuthority("NH"));
		assertEquals(Authority.Unallocated, findCodeAuthority("VA"));
		assertEquals(Authority.Unallocated, findCodeAuthority("ZZ"));
		assertEquals(Authority.ITU, findCodeAuthority("RZ"));
		assertEquals(Authority.ITU, findCodeAuthority("SB"));
		assertEquals(Authority.ITU, findCodeAuthority("RM"));
		assertEquals(Authority.Maritime, findCodeAuthority("OC"));
		assertEquals(Authority.Maritime, findCodeAuthority("OK"));
		assertEquals(Authority.Maritime, findCodeAuthority("OA"));
		assertEquals(Authority.Maritime, findCodeAuthority("OI"));
		assertEquals(Authority.ICAO, findCodeAuthority("KH"));
		assertEquals(Authority.ICAO, findCodeAuthority("BF"));
		assertNull(findCodeAuthority("XXX"));
		assertNull(findCodeAuthority("X"));
		assertNull(findCodeAuthority("oc"));
		assertNull(findCodeAuthority(""));
		assertNull(findCodeAuthority(null));
	}

}
