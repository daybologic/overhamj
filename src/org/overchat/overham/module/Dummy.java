/**
 * 
 */
package org.overchat.overham.module;

import org.overchat.overham.module.interfaces.Module;

/**
 * @author david.palmer
 *
 */
public class Dummy implements Module {

	/**
	 * 
	 */
	public Dummy() {
		// TODO Auto-generated constructor stub
	}

	@Override
	public String call(String name) {
		// TODO Auto-generated method stub
		return "Dummy module call: " + name;
	}

}
