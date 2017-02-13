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
	/**
	 * 
	 */
	public Server() {
		// TODO Auto-generated constructor stub
		this.classLoader = new Loader();
		Thread.currentThread().setContextClassLoader(classLoader);
	}

	public Module moduleLookup(final String name) {
		return new Dummy();
	}
}
