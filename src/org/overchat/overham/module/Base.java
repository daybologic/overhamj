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
 * This file contains the org.overchat.overham.module.Base class.  This class
 * must be subclassed by all modules under the org.overchat.overham.modules package hierarchy.
 * @author duncan.palmer
 */
package org.overchat.overham.module;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.UUID;

import org.overchat.overham.Response;
import org.overchat.overham.Server;
import org.overchat.overham.module.CallStyle;

import net.sf.json.JSONObject;

/**
 * This is the Base class on which all modules under the org.overchat.overham.modules.* package
 * are based.  All classes must extend org.overchat.overham.module.Base
 */
public abstract class Base {
	/**
	 * owner is the org.overchat.overham.Server which is in control of and hosting the module
	 * which extends this Base.  It is assigned by init() and cannot be changed during the
	 * lifetime of a module.  It is directly accessible by all modules via subclassing.
	 */
	protected Server owner; // FIXME should not be modifiable from subclasses

	/**
	 * TODO
	 */
	private Map<String, Integer> userMethodMap; // TODO Integer will one day be function pointer?

	/**
	 * The userMethodMimeMap describes the MIME type presented to the client
	 */
	private Map<String, String> userMethodMimeMap;

	/**
	 * The userMethodCallStyleMap will be phased out as all modules convert to use org.overchat.overham.module.ReturnData
	 */
	private Map<String, CallStyle> userMethodCallStyleMap;

	/**
	 * Module initialization routine (used instead of a standard constructor).
	 * As we are using a custom module loader - derived from ClassLoader
	 * (org.overchat.overham.module.Loader)
	 * We cannot pass parameters to the constructor easily, and it is easier to avoid this
	 * and provide our own init routine.  This is called by the module loader, if a class
	 * is loaded successfully, and simply lets the module know the address of the owning
	 * server, so that callsbacks can be made vis the owner field.
	 */
	public void init(Server server) {
		this.owner = server;
		this.userMethodMap = new HashMap<String, Integer>();
		this.userMethodMimeMap = new HashMap<String, String>();
		this.userMethodCallStyleMap = new HashMap<String, CallStyle>();
	}

	public List<String> calls() {
		return new ArrayList<String>(userMethodMap.keySet());
	}

	/**
	 * Standard helper for building both the exitCode and the error string for
	 * the user.
	 */
	protected JSONObject buildErrorForUser(JSONObject output, final ExitCodes exitCode) {
		output.accumulate("error", exitCode.ordinal());
		return output;
	}

	/**
	 * This call is used when call() is used against a module, but that method does not
	 * exist.
	 */
	protected JSONObject noSuchCall(JSONObject output) {
		ExitCodes exitCode = ExitCodes.NO_SUCH_COMMAND;
		output = buildErrorForUser(output, exitCode);
		return output;
	}

	public String callAndDecode(String methodName, Map<String, String> requestParams) {
		JSONObject result = this.call(methodName, requestParams);

		if (result == null) {
			result = new JSONObject();
			java.lang.System.out.println(String.format(
				"Whoops hit call returning NULL with methodName %s",
				methodName
			));
			result = buildErrorForUser(result, ExitCodes.FAILURE);
		}

		return result.toString(8, 8);
	}

	/**
	 * This basic call should be overridden in subclasses
	 */
	public JSONObject call(final String methodName, Map<String, String> requestParams) {
		java.lang.System.out.println("Whoops hit call() in Base");
		return null;
	}

	public ReturnData callForData(final String methodName, Map<String, String> requestParams) {
		java.lang.System.out.println("Whoops hit callForData() in Base");
		return null;
	}

	protected void registerUserMethod(final String methodName, final String mimeType, final CallStyle callStyle) {
		final String defaultMimeType = "application/json";
		this.userMethodMap.put(methodName, 0);
		this.userMethodMimeMap.put(methodName, mimeType == null ? defaultMimeType : mimeType);
		this.userMethodCallStyleMap.put(methodName, callStyle);
	}

	public String getUserMethodMimeType(final String methodName) {
		return this.userMethodMimeMap.get(methodName);
	}

	public CallStyle getUserMethodCallStyle(final String methodName) {
		CallStyle callStyle = this.userMethodCallStyleMap.get(methodName);
		java.lang.System.out.println(String.format("getUserMethodCallStyle('%s'): %s", methodName, callStyle.toString()));
		return callStyle;
	}

	protected Response checkUnimplemented(final Map<String, String> methodParams, List<String> implementedList) {
		for (String methodParam : methodParams.keySet()) {
			if (implementedList.contains(methodParam)) {
				continue;
			}

			return new Response(false, methodParam);
		}

		return new Response(true);
	}

	protected boolean validateUUID(final String id) {
		try {
			UUID.fromString(id);
		} catch (IllegalArgumentException e) {
			return false;
		}

		return true;
	}

	protected String isoDate(final String dateTime) {
		return dateTime.substring(0, 19);
	}
}
