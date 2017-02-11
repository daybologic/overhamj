/**
 * 
 */
package org.overchat.overham;

import org.overchat.overham.module.Dummy;
import org.overchat.overham.module.interfaces.Module;

/**
 * @author david.palmer
 *
 */
public class Server {

	/**
	 * 
	 */
	public Server() {
		// TODO Auto-generated constructor stub
	}

	public Module moduleLookup(final String name) {
		return new Dummy();
	}
}
