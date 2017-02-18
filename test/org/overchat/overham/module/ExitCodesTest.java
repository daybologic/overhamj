package org.overchat.overham.module;

import static org.junit.Assert.*;

import org.junit.Test;

public class ExitCodesTest {

	@Test
	public void testOrdinals() {
		assertEquals(ExitCodes.SUCCESS.ordinal(), 0);
		assertEquals(ExitCodes.FAILURE.ordinal(), 1);
		assertEquals(ExitCodes.MODULE_LOAD_FAIL.ordinal(), 2);
		assertEquals(ExitCodes.UNIMPLEMENTED.ordinal(), 3);
		assertEquals(ExitCodes.MISSING.ordinal(), 4);
		assertEquals(ExitCodes.NO_SUCH_COMMAND.ordinal(), 5);
	}

	@Test
	public void testStrings() {
		assertEquals(ExitCodes.SUCCESS.toString(), "Success");
		assertEquals(ExitCodes.FAILURE.toString(), "Generic failure");
		assertEquals(ExitCodes.MODULE_LOAD_FAIL.toString(), "Module load failure");
		assertEquals(ExitCodes.UNIMPLEMENTED.toString(), "Unimplemented");
		assertEquals(ExitCodes.MISSING.toString(), "Missing mandatory parameter");
		assertEquals(ExitCodes.NO_SUCH_COMMAND.toString(), "No such command");
	}
}
