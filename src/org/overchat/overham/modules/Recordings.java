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
import java.util.List;

import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.ExitCodes;
import org.overchat.overham.module.interfaces.Module;

import net.sf.json.JSONObject;

/**
 * This is the Recordings module. This provides search and download facilities for
 * the many thousands of amateur radio recordings the project has made since 2016.
 *
 * The facilities include date, frequency and mode searches.
 * 
 * @author duncan.palmer
 */
public class Recordings extends Base implements Module {

	/**
	 * 
	 */
	public Recordings() {
		// TODO Auto-generated constructor stub
	}

	public JSONObject userStats(JSONObject output) {
		List<String> dump = new ArrayList<String>();

		// This query fetches the number of uploaded recordings, the total number in the DB and the last time
		// the admin dumped some files from any radio.
		try (
		        ResultSet rs = this.owner.getHamDatabase().query(
		                "SELECT COUNT(uploaded) uploadedCount,COUNT(id) totalCount, MAX(mtime) lastDump FROM ic7100voice")) {
			while (rs.next()) {
				dump.add(rs.getString("uploadedCount"));
			}
		} catch (SQLException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		}

		// This query will get the number of available recording "right now" for anybody
		// "SELECT COUNT(public) FROM ic7100voice voice, ic7100voiceExtra extra WHERE voice.id=extra.id AND public != 0 AND uploaded != 0")) {

		// This query gets averages about metadata only, and other useful facts
		// "SELECT MIN(whenStart) earliest, MAX(whenStart) latest, SUM(msLength) totalTimeSecs, AVG(msLength) avgLengthSecs FROM ic7100voiceExtra)) {

		// Query for mode distribution:
		// SELECT COUNT(mode) `count`, `mode` FROM ic7100voiceExtra GROUP BY mode ORDER by `count`

		// Query for direction distribution:
		// SELECT COUNT(direction) `count`, `direction` FROM ic7100voiceExtra GROUP BY direction ORDER by `count`

		// Distribution by frequency
		// SELECT COUNT(hzFreq) `count`, `hzFreq` FROM ic7100voiceExtra GROUP BY hzFreq ORDER by `hzFreq`

		// Distribution by callsign
		// SELECT COUNT(callsign) `count`, callsign FROM ic7100voiceExtra GROUP BY callsign ORDER BY `count`

		// Distribution by locator
		// SELECT COUNT(maidenhead) `count`, maidenhead FROM ic7100voiceExtra GROUP BY maidenhead ORDER BY `count`

		// Distribution by model
		// SELECT COUNT(model) `count`, model FROM ic7100voiceExtra GROUP BY model ORDER BY `count`

		// Distribution by band (you will need to get band names separately, from the Band module
		// SELECT COUNT(band) `count`, band FROM ic7100voiceExtra GROUP BY band ORDER BY `count`

		output.accumulate("data", dump);
		output = this.buildErrorForUser(output, ExitCodes.SUCCESS);
		return output;
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.userMethodMap.put("download", null);
		this.userMethodMap.put("search", null);
		this.userMethodMap.put("stats", null);
	}

}
