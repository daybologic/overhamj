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
 * This is the ClassLoader for all modules matching pattern org.overchat.overham.modules.*.
 * Tampering with this code may allow your system to be compromised.
 *
 * @author duncan.palmer
 */
package org.overchat.overham.module;

import java.io.BufferedInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.lang.ClassLoader;
import java.net.URL;
import java.util.HashMap;
import java.util.Map;

import org.overchat.overham.module.interfaces.Module;

/**
 *
 */
public class Loader extends ClassLoader {

	private Map<String, Class<?>> classesMap = new HashMap<String, Class<?>>();
	final static String RESTRICT = "org.overchat.overham.module";

	public Loader(ClassLoader parent) {
		super(parent);
		//super(sun.misc.Launcher.getLauncher().getClassLoader());
	}

	// Adding dynamically created classes
	public void defineClass(String name, Class<?> clazz) {
		java.lang.System.out.println("DefineClass " + name);
		classesMap.put(name, clazz);
	}

	@Override
	protected Class<?> findClass(String name) throws ClassNotFoundException {
		// load from parent
		java.lang.System.out.println("findClass " + name);
		String urlName = name.replace('.', '/');
		Class<?> result = findLoadedClass(name);
		if (result != null) {
			return result;
		}
		try {
			result = findSystemClass(name);
		} catch (Exception e) {
			// Ignore these
		}
		if (result != null) {
			return result;
		}
		result = classesMap.get(name);
		if (result == null) {
			throw new ClassNotFoundException(name);
		}
		return result;
	}
}
