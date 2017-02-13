/**
 * Insert copyright notice here
 */
package org.overchat.overham;

/**
 * @author duncan.palmer
 *
 */
 
import static spark.Spark.*;

import org.overchat.overham.Server;

public class Main {

	private static Server server = new Server();

	/**
	 * @param args
	 */
	public static void main(String[] args) {
		// TODO Auto-generated method stub
		System.out.println("Initializing overhamj server");
		get("/system/uptime", (req, res) -> server.moduleLookup("System").call("uptime"));
		get("/dummy/test", (req, res) -> server.moduleLookup("Dummy").call("test"));
		//System.exit(0);
	}
}