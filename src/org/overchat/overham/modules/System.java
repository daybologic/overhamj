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

import java.util.List;
import net.sf.json.*;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.interfaces.Module;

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
		Long uptime = new Long((java.lang.System.currentTimeMillis() - this.owner.getStartTime())/ 1000L);
		return uptime;
	}

	protected List<String> modules() {
		return this.owner.modules();
	}

	protected String userUptime() {
		return this.uptime().toString(); // TODO: Should return JSON
	}

	protected String userModules() {
		JSONObject jsonObject = new JSONObject();
		List<String> modules = this.modules();
		jsonObject.accumulate("data", modules);
		return jsonObject.toString();
	}

	@Override
	public String call(String name) {
		// TODO Auto-generated method stub
		if (name.equals("uptime")) {
			return this.userUptime();
		} else if (name.equals("modules")) {
			return this.userModules();
		} else {
			return "System module call: " + name;
		}
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.userMethodMap.put("modules", null);
		this.userMethodMap.put("uptime", null);
	}
}
