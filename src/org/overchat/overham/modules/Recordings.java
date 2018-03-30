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

import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import org.overchat.overham.HTTPStatus;
import org.overchat.overham.Response;
import org.overchat.overham.Server;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.CallStyle;
import org.overchat.overham.module.ExitCodes;
import org.overchat.overham.module.ReturnData;
import org.overchat.overham.module.interfaces.Module;

import com.amazonaws.services.s3.model.AmazonS3Exception;
import com.amazonaws.services.s3.model.GetObjectRequest;
import com.amazonaws.services.s3.model.S3Object;
import com.amazonaws.services.s3.model.S3ObjectInputStream;

import net.sf.json.JSONObject;

/**
 * This is the Recordings module.  This provides search and download facilities for
 * the many thousands of amateur radio recordings the project has made since 2016.
 *
 * The facilities include date, frequency and mode searches.
 *
 * @author duncan.palmer
 */
public class Recordings extends Base implements Module {

	public Recordings() {
	}

	@Override
	public ReturnData callForData(String methodName, Map<String, String> methodParams) {
		JSONObject jsonObject = new JSONObject();
		if (methodName.equals("download")) {
			return userDownload(jsonObject, methodParams);
		} else if (methodName.equals("search")) {
			return userSearch(jsonObject, methodParams);
		} else if (methodName.equals("stats")) {
			return userStats(jsonObject);
		} else if (methodName.equals("info")) {
			return userInfo(jsonObject, methodParams);
		}

		return null;
	}

	public ReturnData userDownload(JSONObject output, Map<String, String> methodParams) {
		List<Object> boundParams;
		String id = methodParams.get("id");
		S3ObjectInputStream objectStream = null;
		String fileName = null;
		List<String> implemented = new ArrayList<String>(1);
		Response implementedResponse;

		final String q = "SELECT public,uploaded,transcodedPath FROM ic7100voice voice, ic7100voiceExtra extra "
		    + "WHERE voice.id=extra.id AND voice.id = ?";

		if (null == id || 0 == id.length()) {
			return new ReturnData(null, null, new HTTPStatus(400, ExitCodes.MISSING));
		} else {
			if (this.validateUUID(id)) {
				boundParams = new ArrayList<Object>(1);
				boundParams.add(id);
			} else {
				return new ReturnData(null, null, new HTTPStatus(400, ExitCodes.MALFORMED_ARGUMENT));
			}
		}

		implemented.add("id");
		implementedResponse = this.checkUnimplemented(methodParams, implemented);
		if (!implementedResponse.success) {
			java.lang.System.out.println(String.format("'%s' is not implemented", implementedResponse.what));
			return new ReturnData(null, null, new HTTPStatus(412, ExitCodes.UNIMPLEMENTED));
		}

		try (ResultSet rs = this.owner.getHamDatabase().queryDynamic(q, boundParams)) {
			if (rs.next()) {
				if (!rs.getBoolean("public")) { // Recording is restricted
					output = this.buildErrorForUser(output, ExitCodes.FORBIDDEN_ARTIFACT);
					return new ReturnData(null, null, new HTTPStatus(451, ExitCodes.FORBIDDEN_ARTIFACT));
				} else if (rs.getDate("uploaded") == null) { // Recording has not been uploaded
					output = this.buildErrorForUser(output, ExitCodes.TRY_LATER);
					return new ReturnData(null, null, new HTTPStatus(501, ExitCodes.TRY_LATER));
				} else {
					final String bucketName = "19ece944-89d6-11e7-a14b-a413fd9bf184";
					S3Object s3Object;

					java.lang.System.out.println("Fetching recording \"" + id + "\"");
					try {
						s3Object = this.owner.getS3Client().getObject(new GetObjectRequest(bucketName, id));
					} catch (AmazonS3Exception e) {
						return new ReturnData(null, null, new HTTPStatus(e.getStatusCode(), ExitCodes.NOT_FOUND));
					}
					java.lang.System.out.println(s3Object);
					objectStream = s3Object.getObjectContent();

					Path p4 = FileSystems.getDefault().getPath(rs.getString("transcodedPath"));
					fileName = p4.getFileName().toString();
				}
			} else { // Nothing returned, so the metadata must be missing
				output = this.buildErrorForUser(output, ExitCodes.NOT_FOUND);
				return new ReturnData(null, null, new HTTPStatus(404, ExitCodes.MISSING));
			}
		} catch (SQLException e) {
			java.lang.System.out.println(e); // TODO: Log error
			return new ReturnData(null, null, new HTTPStatus(502, ExitCodes.FAILURE));
		} catch (InterruptedException e) {
			java.lang.System.out.println(e); // TODO: Log error
			return new ReturnData(null, null, new HTTPStatus(500, ExitCodes.FAILURE));
		}

		return new ReturnData(objectStream, fileName);
	}

	public ReturnData userInfo(JSONObject output, Map<String, String> methodParams) {
		List<Object> boundParams;
		String id = methodParams.get("id");
		Map<String, Object> data = new HashMap<String, Object>(8);
		ExitCodes exitCode;
		List<String> implemented = new ArrayList<String>(1);
		Response implementedResponse;
		final String q = "SELECT whenStart, msLength, hzFreq, mode, band, direction, callsign, model, maidenhead FROM ic7100voiceExtra WHERE id = ?";

		if (null == id || 0 == id.length()) {
			output = this.buildErrorForUser(output, ExitCodes.MISSING);
			return new ReturnData(output, new HTTPStatus(400, ExitCodes.MISSING));
		} else {
			if (this.validateUUID(id)) {
				boundParams = new ArrayList<Object>(1);
				boundParams.add(id);
			} else {
				return new ReturnData(null, null, new HTTPStatus(400, ExitCodes.MALFORMED_ARGUMENT));
			}
		}

		implemented.add("id");
		implementedResponse = this.checkUnimplemented(methodParams, implemented);
		if (!implementedResponse.success) {
			java.lang.System.out.println(String.format("'%s' is not implemented", implementedResponse.what));
			return new ReturnData(null, null, new HTTPStatus(412, ExitCodes.UNIMPLEMENTED));
		}

		try (ResultSet rs = this.owner.getHamDatabase().queryDynamic(q, boundParams)) {
			if (rs.next()) {
				data.put("whenStart", this.isoDate(rs.getString("whenStart")));
				data.put("length", rs.getInt("msLength"));
				data.put("hzFreq", rs.getInt("hzFreq"));
				data.put("mode", rs.getString("mode"));
				data.put("band", rs.getInt("band"));
				data.put("direction", rs.getString("direction"));
				data.put("callsign", rs.getString("callsign"));
				data.put("model", rs.getString("model"));
				data.put("maidenhead", rs.getString("maidenhead"));
				exitCode = ExitCodes.SUCCESS;
			} else {
				return new ReturnData(null, null, new HTTPStatus(404, ExitCodes.NOT_FOUND));
			}
		} catch (SQLException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		} catch (InterruptedException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		}

		output.accumulate("data", data);
		output = this.buildErrorForUser(output, exitCode);
		return new ReturnData(output);
	}

	public ReturnData userSearch(JSONObject output, Map<String, String> methodParams) {
		List<String> implemented = new ArrayList<String>(2);
		List<Object> boundParams = new ArrayList<Object>();

		String hzFreq = methodParams.get("hzFreq"); // A string in the form "lowest-highest"
		String when = methodParams.get("when"); // A string in the form "earliest-latest"
		String freqType = methodParams.get("freqType"); // A string which is an optional multiplier (ie. MHz)

		Map<String, Object> data = new HashMap<String, Object>();
		List<Object> resultList = new ArrayList<Object>(); // Size depends on result list size
		ExitCodes exitCode = ExitCodes.FAILURE;

		final String baseQ = "SELECT id, whenStart, msLength, hzFreq FROM ic7100voiceExtra WHERE ";
		StringBuilder q = new StringBuilder();
		Response implementedResponse;

		implemented.add("hzFreq");
		implemented.add("when");
		implemented.add("freqType");
		implementedResponse = this.checkUnimplemented(methodParams, implemented);
		if (!implementedResponse.success) {
			java.lang.System.out.println(String.format("'%s' is not implemented", implementedResponse.what));
			return new ReturnData(null, null, new HTTPStatus(412, ExitCodes.UNIMPLEMENTED));
		}

		q.append(baseQ); // Start out with the base query

		if (hzFreq != null) { // Optional
			int dashSep = hzFreq.indexOf("-");
			String lowestStr;
			Integer lowest;

			if (dashSep == -1) { // You didn't put a hyphen for the frequency lower-upper, must a specific frequency
				lowestStr = hzFreq;

				lowest = Integer.valueOf(lowestStr);

				q.append("hzFreq = ? ");
				boundParams.add(lowest);
			} else {
				lowestStr = hzFreq.substring(0, dashSep);
				String highestStr = hzFreq.substring(dashSep + 1, hzFreq.length());

				lowest = Integer.valueOf(lowestStr);
				Integer highest = Integer.valueOf(highestStr);

				if (highest < lowest) {
					return new ReturnData(
						this.buildErrorForUser(output, ExitCodes.RANGE),
						new HTTPStatus(400, ExitCodes.RANGE)
					);
				}

				if (freqType != null) { // Implement freqType (optional, default Hz)
					switch(freqType) {
						case "MHz" : {
							lowest *= 1000000;
							highest *= 1000000;
							break;
						}
						case "kHz" : {
							lowest *= 1000;
							highest *= 1000;
							break;
						}
						case "Hz" : {
							break; // No action but totally legal
						}
						default : {
							return new ReturnData(
								this.buildErrorForUser(output, ExitCodes.UNIMPLEMENTED),
								new HTTPStatus(400, ExitCodes.UNIMPLEMENTED)
							);
						}
					}
				}

				q.append("hzFreq BETWEEN ? AND ? ");
				boundParams.add(lowest);
				boundParams.add(highest);
			}
		} else if (freqType != null) { // You can't specify freqType without hzFreq
			return new ReturnData(
				this.buildErrorForUser(output, ExitCodes.UNIMPLEMENTED),
				new HTTPStatus(400, ExitCodes.UNIMPLEMENTED)
			);
		}

		if (boundParams.size() > 0) {
			q.append("AND ");
		}

		if (when != null) { // Optional
			String earliestStr;
			Integer earliest;

			int dashSep = when.indexOf("-");
			if (dashSep == -1) { // No hyphen? Must not be a range but a specific time
				earliestStr = when;
				earliest = Integer.valueOf(earliestStr);

				q.append("(UNIX_TIMESTAMP(whenStart) = ?) ");
				boundParams.add(earliest);
			} else {
				earliestStr = when.substring(0, dashSep);
				String latestStr = when.substring(dashSep + 1, when.length());

				earliest = Integer.valueOf(earliestStr);
				Integer latest = Integer.valueOf(latestStr);

				if (latest < earliest) {
					return new ReturnData(
						this.buildErrorForUser(output, ExitCodes.RANGE),
						new HTTPStatus(400, ExitCodes.RANGE)
					);
				}

				q.append("(UNIX_TIMESTAMP(whenStart) >= ? AND UNIX_TIMESTAMP(whenStart) <= ?) ");
				boundParams.add(earliest);
				boundParams.add(latest);
			}
		}

		q.append("ORDER BY whenStart LIMIT 1000");

		if (boundParams.size() == 0) { // You didn't specify enough to build a query
			return new ReturnData(null, null, new HTTPStatus(400, ExitCodes.MISSING));
		} else {
			try (ResultSet rs = this.owner.getHamDatabase().queryDynamic(q.toString(), boundParams)) {
				rs.last();
				int rowCount = rs.getRow();
				rs.beforeFirst();

				while (rs.next()) {
					HashMap<String, String> oneResult = new HashMap<String, String>(4);

					oneResult.put("id", rs.getString("id"));
					oneResult.put("whenStart", rs.getString("whenStart"));
					oneResult.put("duration", rs.getString("msLength"));
					oneResult.put("hzFreq", rs.getString("hzFreq"));

					resultList.add(oneResult);
				}
				data.put("resultCount", rowCount);
				data.put("results", resultList);
				exitCode = ExitCodes.SUCCESS;
			} catch (SQLException e) {
				// TODO: Log error
				java.lang.System.out.println(e);
				return null;
			} catch (InterruptedException e) {
				// TODO: Log error
				java.lang.System.out.println(e);
				return null;
			}
		}

		output.accumulate("data", data);
		output = this.buildErrorForUser(output, exitCode);
		return new ReturnData(output, new HTTPStatus(200, exitCode));
	}

	public ReturnData userStats(JSONObject output) {
		Map<String, String> data = new HashMap<String, String>(3);
		final String q = "SELECT COUNT(uploaded) uploadedCount,COUNT(id) totalCount, MAX(mtime) " +
		    "lastDump FROM ic7100voice";

		final String q2 = "SELECT COUNT(public) available FROM ic7100voice voice, ic7100voiceExtra extra " +
		    "WHERE voice.id=extra.id AND public != 0 AND uploaded != 0";

		final String q3 = "SELECT MIN(whenStart) earliest, MAX(whenStart) latest, " +
		    "SUM(msLength) totalTimeSecs, AVG(msLength) avgLengthSecs FROM ic7100voiceExtra";

		final String q4 = "SELECT COUNT(mode) `count`, `mode` FROM ic7100voiceExtra GROUP BY mode ORDER by `count`";

		// This query fetches the number of uploaded recordings, the total number in the DB and the last time
		// the admin dumped some files from any radio.
		try (ResultSet rs = this.owner.getHamDatabase().queryDynamic(q)) {
			while (rs.next()) {
				data.put("uploadedCount", rs.getString("uploadedCount"));
				data.put("totalCount", rs.getString("totalCount"));
				data.put("lastDump", this.isoDate(rs.getString("lastDump")));
			}
		} catch (SQLException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		} catch (InterruptedException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		}

		// This query will get the number of available recording "right now" for anybody
		try (ResultSet rs = this.owner.getHamDatabase().queryDynamic(q2)) {
			while (rs.next()) {
				data.put("available", rs.getString("available"));
			}
		} catch (SQLException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		} catch (InterruptedException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		}

		// This query gets averages about metadata only, and other useful facts
		try (ResultSet rs = this.owner.getHamDatabase().queryDynamic(q3)) {
			while (rs.next()) {
				data.put("earliest", this.isoDate(rs.getString("earliest")));
				data.put("latest", this.isoDate(rs.getString("latest")));
			}
		} catch (SQLException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		} catch (InterruptedException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		}

		// Query for mode distribution:
		try (ResultSet rs = this.owner.getHamDatabase().queryDynamic(q4)) {
			while (rs.next()) {
				final String mode = rs.getString("mode");
				if (0 == mode.length())
					continue;
				data.put("mode:" + mode, rs.getString("count"));
			}
		} catch (SQLException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		} catch (InterruptedException e) {
			// TODO: Log error
			java.lang.System.out.println(e);
			return null;
		}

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

		output.accumulate("data", data);
		output = this.buildErrorForUser(output, ExitCodes.SUCCESS);
		return new ReturnData(output, new HTTPStatus(200, ExitCodes.SUCCESS));
	}

	@Override
	public void init(Server server) {
		super.init(server);
		this.registerUserMethod("download", "application/octet-stream", CallStyle.RETURN_DATA);
		this.registerUserMethod("info", null, CallStyle.RETURN_DATA);
		this.registerUserMethod("search", null, CallStyle.RETURN_DATA);
		this.registerUserMethod("stats", null, CallStyle.RETURN_DATA);
	}

}
