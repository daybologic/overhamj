/**
 * 
 */
package org.overchat.overham.module;

import org.overchat.overham.Server;
import org.overchat.overham.module.interfaces.Module;

/**
 * @author duncan.palmer
 *
 */
public class System extends Base implements Module {

	/**
	 * 
	 */
	public System() {
	}

	protected String userUptime() {
		Long uptime = new Long((java.lang.System.currentTimeMillis() - this.owner.getStartTime())/ 1000L);
		return uptime.toString();
	}

	@Override
	public String call(String name) {
		// TODO Auto-generated method stub
		if (name.equals("uptime")) {
			return this.userUptime();
		} else {
			return "System module call: " + name;
		}
	}
}
