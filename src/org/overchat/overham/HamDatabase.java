/**
 * TODO: Copyright notice
 */
package org.overchat.overham;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;

/**
 * @author duncan.palmer
 * The HamDatabase is a shared module, accessible to modules, via the Server,
 * for resolving static data, which does not change at run-time, such as QCode
 * meanings or country information.  In the future, we may provide a databases
 * package, and provide other types of database, such as cached information from QRZ.com
 */
public class HamDatabase {

	/**
	 * Hold a reference to the connection to the database.
	 * Not for direct use outside of the class.
	 */
	private Connection connection = null;

	//
	ResultSet resultSet = null;
	Statement statement = null;

	private Connection connect() throws SQLException {
		//Class.forName("org.sqlite.JDBC");
		if (this.connection == null)
			this.connection = DriverManager.getConnection("jdbc:sqlite:HamDatabase.db");

		return this.connection;
	}
	
	void query(final String query) throws SQLException {
		Statement statement = this.connect().createStatement();
		ResultSet resultSet = statement.executeQuery(query);  
		while (resultSet.next()) {
		}
	}
}
