/**
 * TODO: Copyright
 */
package org.overchat.overham.modules;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;
import org.overchat.overham.modules.qcode.CodeClass;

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
	public void testFindCodeClass() {
		assertEquals(CodeClass.ITU, findCodeClass("SL"));
		assertEquals(CodeClass.ICAO, findCodeClass("NH"));
		assertEquals(CodeClass.Unallocated, findCodeClass("VA"));
		assertEquals(CodeClass.Unallocated, findCodeClass("ZZ"));
		assertEquals(CodeClass.ITU, findCodeClass("RZ"));
		assertEquals(CodeClass.ITU, findCodeClass("SB"));
		assertEquals(CodeClass.ITU, findCodeClass("RM"));
		assertEquals(CodeClass.Maritime, findCodeClass("OC"));
		assertEquals(CodeClass.Maritime, findCodeClass("OK"));
		assertEquals(CodeClass.Maritime, findCodeClass("OA"));
		assertEquals(CodeClass.Maritime, findCodeClass("OI"));
		assertEquals(CodeClass.ICAO, findCodeClass("KH"));
		assertEquals(CodeClass.ICAO, findCodeClass("BF"));
	}

}
