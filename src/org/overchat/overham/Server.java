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

package org.overchat.overham;

import static spark.Spark.get;

import java.io.IOException;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.apache.commons.lang.StringUtils;
import org.overchat.overham.config.Configuration;
import org.overchat.overham.db.HamDatabase;
import org.overchat.overham.module.CallStyle;
import org.overchat.overham.module.Loader;
import org.overchat.overham.module.ReturnData;
import org.overchat.overham.module.interfaces.Module;
import org.reflections.Reflections;
import org.reflections.scanners.ResourcesScanner;

import com.amazonaws.auth.profile.ProfileCredentialsProvider;
import com.amazonaws.services.s3.AmazonS3;
import com.amazonaws.services.s3.AmazonS3Client;
import com.google.common.io.Files;
import com.google.common.io.Resources;

/**
 * @author duncan.palmer
 *
 */
public class Server {

	Loader classLoader;
	final private long startTime;
	private HamDatabase hamDatabase;
	private Configuration config;
	private AmazonS3 s3Client;

	@SuppressWarnings("deprecation")
	public Server() {
		this.classLoader = new Loader(classLoader);
		Thread.currentThread().setContextClassLoader(classLoader);
		this.startTime = java.lang.System.currentTimeMillis();
		this.config = new Configuration();
		this.s3Client = new AmazonS3Client(new ProfileCredentialsProvider("src/main/resources/overhamj.ini", "s3"));
		this.hamDatabase = new HamDatabase(config);
	}

	public Module moduleLookup(final String name) {
		Class<?> moduleClass = null;
		Module module = null;

		try {
			moduleClass = classLoader.loadClass("org.overchat.overham.modules." + name);
		} catch (ClassNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}

		try {
			module = (Module) moduleClass.newInstance();
		} catch (InstantiationException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (IllegalAccessException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		if (module != null) {
			module.init(this);
		}

		return module;
	}

	/**
	 * Primarily of importance to the System module's uptime
	 * function.  Any module is allowed to query when the server started.
	 * The result is the value of java.lang.System.currentTimeMillis() as
	 * it was when the Server was created.
	 */
	public long getStartTime() {
		return this.startTime;
	}

	/**
	 * Returns a handle to the database object.  All modules may interrogate this
	 * database.
	 */
	public HamDatabase getHamDatabase() {
		return this.hamDatabase;
	}

	public AmazonS3 getS3Client() {
		return this.s3Client;
	}

	public List<String> modules() {
		List<String> modules = new ArrayList<String>();
		final String testClassPatternString = "Test\\.class$";
		Pattern testClassPattern = Pattern.compile(testClassPatternString);
		Reflections reflections = new Reflections("org.overchat.overham.modules", new ResourcesScanner());
		Set<String> paths = reflections.getResources(Pattern.compile("^[A-Z]{1}[A-Za-z]*\\.class$"));

		for (String path : paths) {
			int count;

			Matcher testClassMatcher = testClassPattern.matcher(path);
			if (testClassMatcher.find()) {
				// If it matches the test pattern, it can't be legit
				continue;
			}

			count = StringUtils.countMatches(path, "/");
			if (count != 4) continue;
			String moduleName = Files.getNameWithoutExtension(path);
			URL resource = getClass().getClassLoader().getResource(path);
			try {
				Resources.toString(resource, StandardCharsets.UTF_8);
			} catch (IOException e) {
				// TODO Auto-generated catch block
				e.printStackTrace();
			}
			modules.add(moduleName);
			java.lang.System.out.println("Module: " + moduleName);
		}

		java.lang.System.out.println(String.format(
			"There are %d modules in the system",
			modules.size()
		));
		return modules;
	}

	public String buildRoutePath(final String moduleName, final String methodName) {
		StringBuilder sb = new StringBuilder(moduleName.toLowerCase());
		if (methodName.length() > 0) {
			sb.append("/");
			sb.append(methodName);
		}
		return sb.toString();
	}

	@SuppressWarnings("deprecation")
	public void init() {
		List<String> modules = this.modules();
		for (final String moduleName : modules) { // First letter is uppercase
			Module module = this.moduleLookup(moduleName);
			if (module == null) continue;
			List<String> methods = module.calls();
			for (final String methodName : methods) {
				String routePath = buildRoutePath(moduleName, methodName);
				final String methodMimeType = module.getUserMethodMimeType(methodName);
				java.lang.System.out.println("Created route path: " + routePath + " (" + methodMimeType + ")");

				get(routePath, (req, res) -> { // This Lambda requires Java 1.8
					Map<String, String> requestParams = new HashMap<String, String>();
					Set<String> argNames = req.queryParams();
					for (String argName : argNames) {
						requestParams.put(argName, req.queryParams(argName));
					}

					res.raw().setCharacterEncoding("utf-8");
					res.raw().addHeader("Content-Type", methodMimeType);

					if (CallStyle.LEGACY == moduleLookup(moduleName).getUserMethodCallStyle(methodName)) {
						return moduleLookup(moduleName).callAndDecode(methodName, requestParams);
					} else { // New style ReturnData (advanced processing)
						int singleByte;
						int byteCount = 0;

						ReturnData returnData = moduleLookup(moduleName).callForData(methodName, requestParams);
						if (null == returnData) {
							java.lang.System.out.println("FIXME: Sack off returning null");
							return null;
						}

						res.raw().setStatus(returnData.httpStatus.code, returnData.httpStatus.formatMessage());
						if (returnData.fileName != null) {
							res.raw().addHeader("Content-Disposition", "attachment; filename=\"" + returnData.fileName + "\"");
							res.raw().addHeader("Accept-Ranges", "none");
							res.raw().addHeader("Cache-Control", "no-cache");
							res.raw().addHeader("MIME-Version", "1.0");
							res.raw().addHeader("Content-Transfer-Encoding", "binary");
						}

						if (returnData.inputStream != null) {
							while ((singleByte = returnData.inputStream.read()) > -1) {
								res.raw().getOutputStream().write(singleByte);
								byteCount++;
							}
							res.raw().setContentLength(byteCount);
							returnData.inputStream.close();

							res.raw().flushBuffer();
							res.raw().getOutputStream().close();
						}

						if (returnData.jsonOutput == null) {
							return res.raw();
						} else {
							return returnData.jsonOutput;
						}
					}
				});
			}
		}
	}
}
