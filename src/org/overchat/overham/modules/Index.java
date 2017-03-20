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

import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.ExitCodes;
import org.overchat.overham.module.interfaces.Module;

import net.sf.json.JSONObject;

/**
 * Index module - Provides the /index/routes service.
 * Provides a list of all possible modules and their calls in one list.
 */
public class Index extends Base implements Module {

	/**
	 * This is the main entrypoint which is called with the name of the method the
	 * user requested to call.  A JSON structure is returned.
	 * @param name
	 */
	@Override
	public JSONObject call(String methodName, Map<String, String> methodParams) {
		JSONObject jsonObject = new JSONObject();
		if (methodName.equals("routes")) {
			return userRoutes(jsonObject);
		}
		return null;
	}

	@Override
	public String callAndDecode(String methodName, Map<String, String> requestParams) {
		if (methodName.equals("")) { // Special processing, no JSON (/index page)
			return readIndex();
		} else { // Normal processing for all other methods
			return super.callAndDecode(methodName, requestParams);
		}
	}

	public JSONObject userRoutes(JSONObject output) {
		List<String> routeList = new ArrayList<String>();
		List<String> moduleNames = owner.modules();
		for (String moduleName : moduleNames) {
			Module module = owner.moduleLookup(moduleName);
			if (module == null) continue;
			List<String> callNames = module.calls();
			for (String callName : callNames) {
				routeList.add(owner.buildRoutePath(moduleName, callName));
			}
		}
		output.accumulate("data", routeList);
		return this.buildErrorForUser(output, ExitCodes.SUCCESS);
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.userMethodMap.put("routes", null);
		this.userMethodMap.put("", null); // Special entry for '/index' itself
	}

	private String readIndex() {
		StringBuilder contents = new StringBuilder();

		try {
			byte[] buffer = new byte[128];
			InputStream is = getClass().getClassLoader().getResourceAsStream("src/main/resources/index.html");
			while (is.read(buffer, 0, 128) != -1) {
				for(byte b : buffer) {
					contents.append(b);
				}
			}
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		return contents.toString();
	}
}
