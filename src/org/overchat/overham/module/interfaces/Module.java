/**
 * 
 */
package org.overchat.overham.module.interfaces;

import org.overchat.overham.Server;

/**
 * @author david.palmer
 *
 */
public interface Module {
	public String call(final String name);

	public void init(Server server);
}
