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
 * File containing the definition of the Module interface.
 * All supported modules within org.overchat.overham.modules.* must implement
 * this interface.
 *
 * @author duncan.palmer
 */
package org.overchat.overham.module.interfaces;

import java.util.List;
import java.util.Map;

import org.overchat.overham.Server;
import org.overchat.overham.module.CallStyle;
import org.overchat.overham.module.ReturnData;

import net.sf.json.JSONObject;

/**
 * Module interface which must be implemented by all supported modules.
 * All modules under the org.overchat.overham.modules.* hierarchy must implement
 * this interface.
 */
public interface Module {
	/**
	 * Allows the user to call a specifically named public method within a module,
	 * and a JSON result is returned.
	 */
	public JSONObject call(String methodName, Map<String, String> requestParams);

	/**
	 * Returns a list of supported user commands.
	 * This list is in addition to any mandatory calls (TODO)
	 */
	List<String> calls();

	/**
	 * Initialze a module.
	 * Performed by the Loader.
	 */
	public void init(Server server);

	public String callAndDecode(String methodName, Map<String, String> requestParams);

	public ReturnData callForData(final String methodName, Map<String, String> requestParams);

	public String getUserMethodMimeType(String methodName); // Provided by Base

	public CallStyle getUserMethodCallStyle(final String methodName); // Provided by Base
}
