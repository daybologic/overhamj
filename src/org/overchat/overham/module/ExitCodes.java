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
 * These exit codes are returned on all REST queries back to the client.
 * They are public, documented values, and should not be changed without
 * notice to users.
 *
 * @author duncan.palmer
 */
package org.overchat.overham.module;

/**
 * Resistor module - provides encoding/decoding of resistors.
 */
public enum ExitCodes {

	/**
	 * SUCCESS
	 * This zero code indicates that the call was successful.
	 */
	SUCCESS { // 0
		@Override
		public String toString() {
			return "Success";
		}
	},

	/**
	 * FAILURE
	 * Where no more specific error code is available, this error is used.
	 * It is not recommended.
	 */
	FAILURE { // 1
		@Override
		public String toString() {
			return "Generic failure";
		}
	},

	/**
	 * MODULE_LOAD_FAIL
	 * The requested module is corrupt, or not available.
	 * You should check server logs for interpreter errors.
	 * Additionally, check case-sensitivity and spelling of the
	 * module name.
	 */
	MODULE_LOAD_FAIL { // 2
		@Override
		public String toString() {
			return "Module load failure";
		}
	},

	/**
	 * UNIMPLEMENTED
	 * The command is recognized by the module, but has not been implemented yet.
	 * This means it may be implemented in the future, or it may not be
	 * appropriate.
	 */
	UNIMPLEMENTED { // 3
		@Override
		public String toString() {
			return "Unimplemented";
		}
	},

	/**
	 * MISSING
	 * Missing mandatory, user data; you need to check that all mandatory parameters
	 * from the help information have been sent appropriately.  A C<missing> key will
	 * also be returned, stating the first found mandatory key which was missing.
	 */
	MISSING { // 4
		@Override
		public String toString() {
			return "Missing mandatory parameter";
		}
	},

	/**
	 * NO_SUCH_COMMANND
	 * The module does not support this command.  This is different from
	 * $UNIMPLEMENTED, which means the command is recognized but not
	 * supported.  This is most likey a user-error.
	 */
	NO_SUCH_COMMAND { // 5 (formerly 3)
		@Override
		public String toString() {
			return "No such command";
		}
	},

	/**
	 * NOT_FOUND
	 * Whatever you looked up does not exist.  nb. This is always used for specifics,
	 * for example, if you look up a QCode, and we don't know it, we use this error.
	 * It is not used for more fundamental issues, such as using a module which isn't
	 * loaded.
	 */
	NOT_FOUND { // 6
		@Override
		public String toString() {
			return "Not found";
		}
	},

	/**
	 * MALFORMED_ARGUMENT
	 * One of the user-supplied arguments is in the wrong format.
	 * For example, passing a String, where an Integer was expected.
	 * Sometimes, an argument can be half parsed but the user has made a more obvious
	 * mistake, such as when a range is specified in reverse, so in that case check
	 * RANGE is used instead.
	 */
	MALFORMED_ARGUMENT { // 7
		@Override
		public String toString() {
			return "Malformed argument";
		}
	},

	/**
	 * FORBIDDEN_ARTIFACT
	 * The artifact has been restricted by the administrator,
	 * for your level of access to the server.
	 */
	FORBIDDEN_ARTIFACT { // 8
		@Override
		public String toString() {
			return "Access to this artifact is forbidden";
		}
	},

	/**
	 * TRY_LATER
	 * The resource you are trying to access is not yet available, but will
	 * be later.  This is normally the result of a long-running batch process,
	 * where metadata has become available, but the actual artifact is not yet
	 * available.
	 */
	TRY_LATER { // 9
		@Override
		public String toString() {
			return "This resource is not yet available";
		}
	},

	/**
	 * RANGE
	 * The range you specified is impossible or out of chronolgical order.
	 */
	RANGE { // 10
		@Override
		public String toString() {
			return "Range impossible!";
		}
	},
};
