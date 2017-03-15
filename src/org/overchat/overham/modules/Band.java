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

package org.overchat.overham.modules;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import net.sf.json.*;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.ExitCodes;
import org.overchat.overham.module.interfaces.Module;

/**
 * This is the Band module.
 * This object provides access to a static database consisting of all known
 * amateur bands, worldwide, and the schedule for the maximum power available
 * to licence holders on those bands, and any other data we can provide.
 *
 * This information is a rapidly changing resource, and users are encouraged
 * to report any discrepancies to the authors, and it possible, provide patches.
 *
 * We support a comprehensive band search facility and a lookup facility (by id)
 * Typically both calls are required to resolve a frequency into Amateur band information.
 *
 * @author duncan.palmer
 */
public class Band extends Base implements Module {

	@Override
	public JSONObject call(String methodName, Map<String, String> requestParams) {
		JSONObject jsonObject = new JSONObject();
		if (methodName.equals("lookup")) {
			return this.userLookup(jsonObject, requestParams);
		} else if (methodName.equals("search")) {
			return this.userSearch(jsonObject, requestParams);
		} else if (methodName.equals("validate")) {
			return this.userValidate(jsonObject, requestParams);
		} else {
			return this.noSuchCall(jsonObject);
		}
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.userMethodMap.put("lookup", null);
		this.userMethodMap.put("search", null);
		this.userMethodMap.put("validate", null);
	}

	/**
	 * The lookup method resolves an id to all known band data, but you need the id first.
	 * The id of the band is subject to change between releases, and you should
	 * therefore call the C<search> method first.
	 */
	public JSONObject userLookup(JSONObject output, Map<String, String> methodParams) {
		List<String> boundParams;

		if (methodParams.get("id") != null && !methodParams.get("id").isEmpty()) {
			boundParams = new ArrayList<String>(1);
			boundParams.add(methodParams.get("id"));
		} else {
			output = this.buildErrorForUser(output, ExitCodes.MISSING);
			return output;
		}

		final String q = "SELECT b.id, b.country, n.name, l.lower, l.upper "
		    + "FROM bandNames n, bands b, bandLimits l "
		    + "WHERE b.bandLimit=l.id AND b.bandName=n.id AND b.id = ? LIMIT 1";

		try {
			ResultSet rs = this.owner.getHamDatabase().query(q, boundParams);
			if (rs.next()) {
				Map<String, String> data = new HashMap<String, String>(3);
				data.put("id", rs.getString("id"));
				data.put("country", rs.getString("country"));
				data.put("name", rs.getString("name"));
				data.put("lower", rs.getString("lower"));
				data.put("upper", rs.getString("upper"));
				output.accumulate("data", data);
				output = this.buildErrorForUser(output, ExitCodes.SUCCESS);
			} else {
				output = this.buildErrorForUser(output, ExitCodes.NOT_FOUND);
			}
		} catch (SQLException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		}

		return output;
	}

	/**
	 * Find a band id, which may be passed to <b>lookup</b>..
	 * Zero is returned on failure to find such a band.
	 *
	 * The following criteria are recognized:
	 *
	 * id; you probably don't know this, but if you do, it's a shortcut.
	 * This is provided to avoid special handling in client code.  Clearly
	 * you are shortcutting and the id you provided, will be returned, provided
	 * other criteria don't conflict, and the id exists in the database.
	 *
	 * country; A two-character country-code.  If you do not specify this, but
	 * specify C<hz> instead, bands from multiple countries may be returned.
	 * If specified alone, all bands from a country will be returned.
	 *
	 * hz; The frequency in Hz; we know the upper and lower frequency limits
	 * of the bands, so this is a good critereon.
	 */
	public JSONObject userSearch(JSONObject output, Map<String, String> methodParams) {
		int rowCount = 0;
		List<String> additional = new ArrayList<String>();
		List<String> boundParams = new ArrayList<String>();
		StringBuilder q = new StringBuilder("SELECT b.id FROM bands b, bandLimits l WHERE b.bandLimit = l.id ");

		if (methodParams.get("id") != null || methodParams.get("hz") != null || methodParams.get("country") != null) {
			q.append("AND ");
		}

		if (methodParams.get("country") != null) {
			additional.add("b.country = ?");
			boundParams.add(methodParams.get("country"));
		}

		if (methodParams.get("id") != null) {
			additional.add("b.id = ?");
			boundParams.add(methodParams.get("id"));
		}

		if (methodParams.get("hz") != null) {
			additional.add("l.upper >= ?");
			boundParams.add(methodParams.get("hz"));

			additional.add("l.lower <= ?");
			boundParams.add(methodParams.get("hz"));
		}

		q.append(String.join(" AND ", additional));

		try {
			java.lang.System.out.println(q.toString());
			ResultSet rs = this.owner.getHamDatabase().query(q.toString(), boundParams);
			while (rs.next()) {
				Map<String, String> data = new HashMap<String, String>(1);
				int id = rs.getInt("id");
				data.put("id", new Integer(id).toString());
				output.accumulate("data", data);
				output = this.buildErrorForUser(output, ExitCodes.SUCCESS);
				rowCount++;
			}
		} catch (SQLException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		}

		if (rowCount == 0) {
			java.lang.System.out.println("Row count is zero"); // Debug
			output = this.buildErrorForUser(output, ExitCodes.NOT_FOUND);
		}
		// FIXME: What about returning multiple band results, which can happen if country not specified
		return output;
	}

	public JSONObject userValidate(JSONObject output, Map<String, String> methodParams) {
		//my ($self) = @_;
	//my ($ref, $isValid);

	//$self->logger->debug('Looking up id %u in bands table', $self->id);
	//$ref = $self->db->fetchOne('SELECT id FROM bands WHERE id = ?', $self->id);

	//$self->logger->trace(Dumper $ref);

	//return ($ref->{id}) ? (1) : (0);
		return output;
	}
}
