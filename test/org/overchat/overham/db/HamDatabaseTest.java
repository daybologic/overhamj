/**
 * TODO: COPYRIGHT
 */
package org.overchat.overham.db;

import static org.junit.Assert.*;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.List;

import org.junit.After;
import org.junit.AfterClass;
import org.junit.Before;
import org.junit.BeforeClass;
import org.junit.Test;

/**
 * @author duncan.palmer
 *
 */
public class HamDatabaseTest extends HamDatabase {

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
	public void test() throws SQLException, ClassNotFoundException {
		List<String> expect = new ArrayList<String>(1);
		expect.add("Can you acknowledge receipt?");

		List<String> actual = new ArrayList<String>(1);
		ResultSet resultSet = this.query("SELECT meaningTx FROM qcodes WHERE code = 'SL'");
		while (resultSet.next()) {
			actual.add(resultSet.getString("meaningTx"));
		}

		assertEquals(expect, actual);
	}

}
