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

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.CallStyle;
import org.overchat.overham.module.ExitCodes;
import org.overchat.overham.module.interfaces.Module;

import net.sf.json.JSONObject;

/**
 * This is the System module.  This provides basic services which are not
 * related to amateur radio.  It allows remote shutdown, service health checking,
 * uptime, and system information.
 *
 * @author duncan.palmer
 */
public class System extends Base implements Module {

	/**
	 * 
	 */
	public System() {
	}

	protected Long uptime() {
		Long uptime = new Long((java.lang.System.currentTimeMillis() - this.owner.getStartTime()) / 1000L);
		return uptime;
	}

	protected List<String> modules() {
		return this.owner.modules();
	}

	protected JSONObject userUptime(JSONObject output) {
		Long uptime = this.uptime();
		HashMap<String, Long> data = new HashMap<String, Long>();
		data.put("seconds", uptime);
		output.accumulate("data", data);
		return output;
	}

	protected JSONObject userError(JSONObject output, Map<String, String> requestParams) {
		if (!requestParams.containsKey("id")) {
			return buildErrorForUser(output, ExitCodes.MISSING);
		}

		Integer errorOrdinal;

		try {
			errorOrdinal = Integer.parseInt(requestParams.get("id"));
		} catch (NumberFormatException e) {
			// TODO: Log actual exception e, and what user sent us
			return buildErrorForUser(output, ExitCodes.MALFORMED_ARGUMENT);
		}

		Map<String, String> data = new HashMap<String, String>(3);
		ExitCodes exitCode;

		try {
			exitCode = ExitCodes.values()[errorOrdinal];
		} catch (ArrayIndexOutOfBoundsException e) {
			// TODO: Log actual exception e, and what user sent us
			return buildErrorForUser(output, ExitCodes.NOT_FOUND);
		}

		data.put("id", errorOrdinal.toString());
		data.put("symbolic", exitCode.name());
		data.put("message", exitCode.toString());

		output.accumulate("data", data);
		return buildErrorForUser(output, ExitCodes.SUCCESS);
	}

	protected JSONObject userModules(JSONObject output) {
		List<String> modules = this.modules();
		output.accumulate("data", modules);
		return output;
	}

	protected JSONObject userPing(JSONObject output) {
		output.accumulate("data", "pong");
		return buildErrorForUser(output, ExitCodes.SUCCESS);
	}

	@Override
	public JSONObject call(String methodName, Map<String, String> requestParams) {
		JSONObject jsonObject = new JSONObject();
		if (methodName.equals("uptime")) {
			return this.userUptime(jsonObject);
		} else if (methodName.equals("modules")) {
			return this.userModules(jsonObject);
		} else if (methodName.equals("error")) {
			return this.userError(jsonObject, requestParams);
		} else if (methodName.equals("ping")) {
			return this.userPing(jsonObject);
		} else {
			return this.noSuchCall(jsonObject);
		}
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.registerUserMethod("modules", null, CallStyle.LEGACY);
		this.registerUserMethod("uptime", null, CallStyle.LEGACY);
		this.registerUserMethod("error", null, CallStyle.LEGACY);
		this.registerUserMethod("ping", null, CallStyle.LEGACY);
	}
}
