/*
 * OverHam; An object-orientated ham radio math and tool library
 * Copyright (c) 2015-2017, Duncan Ross Palmer (2E0EOL),
 * All rights reserved.
 *
 * Redistribution and use in source and binary forms, with or without
 * modification, are permitted provided that the following conditions are met:
 *
 *     * Redistributions of source code must retain the above copyright notice,
 *       this list of conditions and the following disclaimer.
 *
 *     * Redistributions in binary form must reproduce the above copyright
 *       notice, this list of conditions and the following disclaimer in the
 *       documentation and/or other materials provided with the distribution.
 *
 *     * Neither the name of the Daybo Logic nor the names of its contributors
 *       may be used to endorse or promote products derived from this software
 *       without specific prior written permission.
 *
 * THIS SOFTWARE IS PROVIDED BY THE COPYRIGHT HOLDERS AND CONTRIBUTORS "AS IS"
 * AND ANY EXPRESS OR IMPLIED WARRANTIES, INCLUDING, BUT NOT LIMITED TO, THE
 * IMPLIED WARRANTIES OF MERCHANTABILITY AND FITNESS FOR A PARTICULAR PURPOSE
 * ARE DISCLAIMED. IN NO EVENT SHALL THE COPYRIGHT OWNER OR CONTRIBUTORS BE
 * LIABLE FOR ANY DIRECT, INDIRECT, INCIDENTAL, SPECIAL, EXEMPLARY, OR
 * CONSEQUENTIAL DAMAGES (INCLUDING, BUT NOT LIMITED TO, PROCUREMENT OF
 * SUBSTITUTE GOODS OR SERVICES; LOSS OF USE, DATA, OR PROFITS; OR BUSINESS
 * INTERRUPTION) HOWEVER CAUSED AND ON ANY THEORY OF LIABILITY, WHETHER IN
 * CONTRACT, STRICT LIABILITY, OR TORT (INCLUDING NEGLIGENCE OR OTHERWISE)
 * ARISING IN ANY WAY OUT OF THE USE OF THIS SOFTWARE, EVEN IF ADVISED OF THE
 * POSSIBILITY OF SUCH DAMAGE.
 */

package org.overchat.overham.db;

import java.io.File;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.List;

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
	private int callCount = 0;

	private Connection connect() throws SQLException, ClassNotFoundException {
		callCount++;
		if (this.connection != null && 0 == (callCount % 100)) {
			this.connection.close();
			this.connection = null;
		}

		Class.forName("org.sqlite.JDBC");
		if (null == this.connection) {
			String resourceName;
			String dbName = "HamDatabase.db";
			String filePath = "src/main/resources/" + dbName;
			File varTmpDir = new File(filePath);
			boolean exists = varTmpDir.exists();
			
			if (exists) {
				resourceName = filePath;
			} else {
				resourceName = ":resource:" + getClass().getResource("/"+dbName);
			}

			this.connection = DriverManager.getConnection("jdbc:sqlite:" + resourceName);
		}

		return this.connection;
	}

	/**
	 * Warning! This is public for now, but direct queries will be
	 * withdrawn in a later version, meaning you will need to subclass
	 * TODO: Make protected
	 */
	public ResultSet query(final String query, final List<Object> boundParams)
			throws SQLException {

		PreparedStatement statement = null;

		try {
			statement = this.connect().prepareStatement(query);
		} catch (ClassNotFoundException e) {
			// TODO: logger
			java.lang.System.out.println(e);
			throw new SQLException("Converted ClassNotFoundException to SQLException", e);
		}

		if (boundParams != null) {
			int paramPos = 0;
			for (Object boundParam : boundParams) {
				if (boundParam instanceof String) {
					statement.setString(++paramPos, (String)boundParam);
				} else if (boundParam instanceof Integer) {
					statement.setInt(++paramPos, (Integer)boundParam);
				} else {
					throw new SQLException("Must pass String or Integer not " + boundParam.getClass().getSimpleName());
				}

				java.lang.System.out.println(String.format(
					"Bound %d: %s",
					paramPos,
					boundParam
				));
			}
		}

		ResultSet resultSet = statement.executeQuery();
		return resultSet;
	}

	/**
	 * Warning! This is public for now, but direct queries will be
	 * withdrawn in a later version, meaning you will need to subclass
	 * TODO: Make protected
	 */
	 public ResultSet query(final String query) throws SQLException {
	 	return query(query, null);
	 }
}
