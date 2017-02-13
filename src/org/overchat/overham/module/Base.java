package org.overchat.overham.module;

import org.overchat.overham.Server;

public abstract class Base {
	Server owner;
	
	public void init(Server server) {
		this.owner = server;
	}
}
