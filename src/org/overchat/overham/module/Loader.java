/**
 * 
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
 * @author duncan.palmer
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