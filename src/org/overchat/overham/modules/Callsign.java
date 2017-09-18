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
 * This is the Dummy module.  This serves as an example on which to base real
 * modules.  This provides no useful services to users of the REST service.
 * It can also be used as a mock service for certain unit tests.
 * @author duncan.palmer
 */
package org.overchat.overham.modules;

import java.util.Map;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.CallStyle;
import org.overchat.overham.module.interfaces.Module;

import net.sf.json.JSONObject;

/**
 * Callsign module - Using the Legacy module, implements worldwide callsign validation.
 */
public class Callsign extends Base implements Module {

	/**
	 * This is the main entrypoint which is called with the name of the method the
	 * user requested to call. A JSON structure is returned.
	 * 
	 * @param methodName
	 * @param methodParams
	 */
	@Override
	public JSONObject call(String methodName, Map<String, String> methodParams) {
		JSONObject jsonObject = new JSONObject();
		if (methodName.equals("info")) {
			return userInfo(jsonObject, methodParams);
		} else if (methodName.equals("validate")) {
			return userValidate(jsonObject, methodParams);
		}
		return null;
	}

	/**
	 * Call the info function and return information about a callsign.
	 * Returns a JSON structure.
	 * 
	 * @param output
	 * @param methodParams
	 */
	public JSONObject userInfo(JSONObject output, Map<String, String> methodParams) {
		methodParams.put("module", "callsign");
		methodParams.put("method", "info");
		return this.owner.moduleLookup("Legacy").call("passthru", methodParams);
	}

	/**
	 * Call the validate function and return information about a callsign.
	 * Returns a JSON structure.
	 * 
	 * @param output
	 * @param methodParams
	 */
	public JSONObject userValidate(JSONObject output, Map<String, String> methodParams) {
		methodParams.put("module", "callsign");
		methodParams.put("method", "validate");
		return this.owner.moduleLookup("Legacy").call("passthru", methodParams);
	}

	/**
	 * Initialize the module (called by Server after loading).
	 * Should not be called subsequently.
	 * Automagically sets the owner field
	 * 
	 * @param server
	 */
	@Override
	public void init(Server server) {
		super.init(server);
		this.registerUserMethod("info", null, CallStyle.LEGACY);
		this.registerUserMethod("validate", null, CallStyle.LEGACY);
	}
}
