/**
 * 
 */
package org.overchat.overham.modules.resistor;

import static org.junit.Assert.*;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * @author duncan.palmer
 *
 */
public class ColorCodeTest {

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

	private ColorCode sut;

	/**
	 * @throws java.lang.Exception
	 */
	@Before
	public void setUp() throws Exception {
		this.sut = new ColorCode(3);
	}

	/**
	 * @throws java.lang.Exception
	 */
	@After
	public void tearDown() throws Exception {
	}

	@Test
	public void testToString() {
		this.sut.setColor(0, Color.GOLD);
		this.sut.setColor(1, Color.RED);
		this.sut.setColor(2, Color.VIOLET);

		assertEquals("GRV", this.sut.toString());
	}

	@Test
	public void testOutOfBounds() {
		Throwable e = null;
		try {
			this.sut.setColor(3, Color.BLACK);
		} catch (Throwable ex) {
			e = ex;
		}
		assertTrue(e instanceof ArrayIndexOutOfBoundsException);

		e = null;
		try {
			this.sut.getColor(3);
		} catch (Throwable ex) {
			e = ex;
		}

		assertTrue(e instanceof ArrayIndexOutOfBoundsException);
	}

	@Test
	public void testDefaultsInGrid() {
		int c = this.sut.bandCount();
		assertEquals(3, c);

		for (int i = 0; i < c; i++) {
			assertEquals(Color.BLACK, this.sut.getColor(i));
		}
	}
}
