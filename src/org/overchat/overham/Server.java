/**
 * 
 */
package org.overchat.overham;

import org.overchat.overham.module.Dummy;
import org.overchat.overham.module.Loader;
import org.overchat.overham.module.interfaces.Module;

/**
 * @author david.palmer
 *
 */
public class Server {

	Loader classLoader;
	final private long startTime;

	/**
	 * 
	 */
	public Server() {
		// TODO Auto-generated constructor stub
		this.classLoader = new Loader(classLoader);
		Thread.currentThread().setContextClassLoader(classLoader);
		this.startTime = java.lang.System.currentTimeMillis();
	}

	public Module moduleLookup(final String name) {
		Class<?> moduleClass = null;
		try {
			moduleClass = classLoader.loadClass("org.overchat.overham.module." + name);
		} catch (ClassNotFoundException e1) {
			// TODO Auto-generated catch block
			e1.printStackTrace();
		}
		Module module = null;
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
			module.init(this)
;		}
	
		return module;
	}
	
	public long getStartTime() {
		return this.startTime;
	}
}
