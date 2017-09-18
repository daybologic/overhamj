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

import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.Reader;
import java.net.URL;
import java.nio.charset.Charset;
import java.util.Iterator;
import java.util.Map;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.CallStyle;
import org.overchat.overham.module.interfaces.Module;

import net.sf.json.JSONArray;
import net.sf.json.JSONException;
import net.sf.json.JSONObject;

/**
 * Legacy module - Interface to the old Perl services.
 * Not direct user services, might be better off under the module package, rather than modules.
 */
public class Legacy extends Base implements Module {

	/**
	 * This is the main entrypoint which is called with the name of the method the
	 * user requested to call. A JSON structure is returned.
	 * 
	 * @param name
	 */
	@Override
	public JSONObject call(String methodName, Map<String, String> requestParams) {
		JSONObject jsonObject = new JSONObject();

		if (methodName.equals("passthru")) {
			// return userPassthru(jsonObject, module, method, value);
			return userPassthru(jsonObject, requestParams);
		}

		return null;
	}

	public JSONObject userPassthru(JSONObject output, Map<String, String> requestParams) {
		java.lang.System.out.println("Entering userPassthru");
		String moduleName = "system";
		String methodName = "uptime";

		String gotten = requestParams.get("module");
		if (gotten != null) {
			moduleName = gotten; // Overridden
			requestParams.remove("module");
		}

		gotten = requestParams.get("method");
		if (gotten != null) {
			methodName = gotten; // Overridden
			requestParams.remove("method");
		}

		StringBuilder url = new StringBuilder(String.format(
		        "http://api.overham.overchat.org/v1/%s/%s",
		        moduleName,
		        methodName));

		Boolean first = true;
		Iterator<Map.Entry<String, String>> entries = requestParams.entrySet().iterator();
		while (entries.hasNext()) {
			Map.Entry<String, String> entry = entries.next();
			java.lang.System.out.println(String.format(
			        "Got request pair %s=%s",
			        entry.getKey(), entry.getValue()));
			String sep = "&";
			if (first) {
				first = false;
				sep = "?";
			}
			url.append(sep + entry.getKey() + "=" + entry.getValue());
		}

		java.lang.System.out.println("Attempting to access " + url);
		try {
			output = readJsonFromUrl(url.toString());
		} catch (IOException | JSONException e) {
			// TODO logger
			java.lang.System.out.println(e);
		}
		return output;
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.registerUserMethod("passthru", null, CallStyle.LEGACY);
	}

	private static String readAll(Reader rd) throws IOException {
		StringBuilder sb = new StringBuilder();
		int cp;
		while ((cp = rd.read()) != -1) {
			sb.append((char) cp);
		}
		return sb.toString();
	}

	private static JSONObject readJsonFromUrl(String url) throws IOException, JSONException {
		InputStream is = new URL(url).openStream();
		JSONObject json = null;
		try {
			BufferedReader rd = new BufferedReader(new InputStreamReader(is, Charset.forName("UTF-8")));
			String jsonText = "[" + readAll(rd) + "]";
			JSONArray hostArray = JSONArray.fromObject(jsonText);

			for (int i = 0; i < hostArray.size(); i++) {
				json = hostArray.getJSONObject(i);
			}
			return json;
		} finally {
			is.close();
		}
	}
}
