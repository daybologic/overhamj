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

import java.util.HashMap;
import java.util.Map;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.CallStyle;
import org.overchat.overham.module.ExitCodes;
import org.overchat.overham.module.interfaces.Module;
import org.overchat.overham.modules.resistor.Color;
import org.overchat.overham.modules.resistor.ColorCode;
import org.overchat.overham.modules.resistor.Encoder;

import net.sf.json.JSONObject;

/**
 * Resistor module - provides encoding/decoding of resistors.
 */
public class Resistor extends Base implements Module {

	private Encoder encoder;

	/**
	 * This is the main entrypoint which is called with the name of the method the
	 * user requested to call.  A JSON structure is returned.
	 *
	 * @param name
	 */
	@Override
	public JSONObject call(String methodName, Map<String, String> methodParams) {
		JSONObject jsonObject = new JSONObject();

		if (methodName.equals("encode")) {
			return userEncode(jsonObject, methodParams);
		} else if (methodName.equals("decode")) {
			return userDecode(jsonObject, methodParams);
		}

		return null;
	}

	public JSONObject userEncode(JSONObject output, Map<String, String> methodParams) {
		Float ohms = (float)0;
		String ohmsStr = methodParams.get("ohms");
		if (ohmsStr != null) {
			ohms = Float.parseFloat(ohmsStr);
		}

		ColorCode colorCode = this.encoder.codeFromValue(ohms);
		Integer bandCount = colorCode.bandCount();
		Map<String, String> bands = new HashMap<String, String>();

		for (Integer i = 0; i < bandCount; i++) {
			String key = String.format("band%d", i);
			bands.put(
			        key,
			        String.format("%d", colorCode.getColor(i).ordinal())
			);
			// TODO: In terse mode, continue afore this point
			key = key + "str";
			bands.put(
			        key,
			        colorCode.getColor(i).toString()
			);
		}
		output.accumulate("data", bands);
		output.accumulate("map", this.getMap()); // TODO: Not in terse mode
		output.accumulate("exitCode", ExitCodes.SUCCESS.ordinal());
		return output;
	}

	private Map<String, String> getMap() {
		Map<String, String> map = new HashMap<String, String>();

		for (Color color : Color.values()) {
			map.put(
			        String.format("%d", color.ordinal()),
			        color.toString()
			);
		}

		return map;
	}

	/**
	 * The opposite of encode but not implemented yet.
	 */
	public JSONObject userDecode(JSONObject output, Map<String, String> methodParams) {
		output.accumulate("error", "TODO: Whoops, you need to write the code for decode");
		output.accumulate("exitCode", ExitCodes.UNIMPLEMENTED.ordinal());
		return output;
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.encoder = new Encoder();
		this.registerUserMethod("encode", null, CallStyle.LEGACY);
		this.registerUserMethod("decode", null, CallStyle.LEGACY);
	}
}
