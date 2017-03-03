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
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

import org.overchat.overham.Server;
import org.overchat.overham.modules.qcode.CodeClass;
import org.overchat.overham.modules.qcode.RangeLimits;
import org.overchat.overham.module.Base;
import org.overchat.overham.module.ExitCodes;
import org.overchat.overham.module.interfaces.Module;

import net.sf.json.JSONObject;

/**
 * This is the QCode module.  This provides QCode lookups for all known QCodes.
 * https://en.wikipedia.org/wiki/Q_code
 * @author duncan.palmer
 */
public class QCode extends Base implements Module {

	/**
	 * This method returns a copy of the string as it is passed, except
	 * anything beginning with 'Q' is stripped of that leading character.
	 * This is used before database lookups, so that we do not waste space in the database.
	 * If 'QSL' is passed, 'SL' is returned.  If 'SL' is passed, 'SL' is returned.
	 * Lowercase is always returned as uppercase.
	 * 
	 * The returned string is always two characters or none, and null is never returned.
	 * Therefore this makes for a very good detainter for user-input.
	 */
	protected String detaintAndResolve(final String qCodeInput) {
		final String failStr = new String("");
		String qCodeOutput = new String(failStr);

		if (qCodeInput == null)
			return qCodeOutput; // Oops!  Make it safe.

		qCodeOutput = qCodeInput.toUpperCase(); // Only deal with uppercase from here

		if (qCodeOutput.length() == 3) { // Proper call
			String prefix = qCodeOutput.substring(0, 1);
			if (prefix.equals("Q")) { // Expected prefix?
				qCodeOutput = qCodeOutput.substring(1, 3); // Strip 'Q' off the beginning
			} else { // Abuse
				return failStr;
			}
		}

		if (qCodeOutput.length() == 2) { // Either processed above, or sent by user as two chars
			for (int i = 0; i < 2; i++) {
				char c = qCodeOutput.charAt(i);
				if (!Character.isLetter(c)) {
					return failStr;
				}
			}
		} else {
			qCodeOutput = failStr;
		}

		return qCodeOutput;
	}

	/**
	 * Given a QCode in the short form 'SL' For 'QSL',
	 * return the class of code.
	 */
	protected CodeClass findCodeClass(final String code) {
		CodeClass ret = null;

		Map<CodeClass, RangeLimits> rangeMap = new HashMap<CodeClass, RangeLimits>(4);
		// Assigned by the International Civil Aviation Organization (ICAO)
		rangeMap.put(CodeClass.ICAO, new RangeLimits("AA", "NZ"));
		rangeMap.put(CodeClass.Maritime, new RangeLimits("OA", "QZ"));
		// Assigned by the International Telecommunications Union (ITU)
		rangeMap.put(CodeClass.ITU, new RangeLimits("RA", "UZ"));
		rangeMap.put(CodeClass.Unallocated, new RangeLimits("VA", "ZZ"));

 //                       if ($value ge $begin && $value le $end) {
  //                              $self->logger->trace('Range match, %s >= %s && %s <= %s', $value, $begin, $value, $end);
    //                            $ret = $issuer;
      //                          last;
        //                }   


		if (2 == code.length()) {
			Set<CodeClass> codeClassSet = rangeMap.keySet();
			Iterator<CodeClass> codeClassIterator = codeClassSet.iterator();
			while (codeClassIterator.hasNext()) {
				CodeClass codeClass = codeClassIterator.next();
				RangeLimits rangeLimits = rangeMap.get(codeClass);
				java.lang.System.out.println(String.format(
					"Test range: %s -> %s",
					rangeLimits.begin, rangeLimits.end
				));
				ret = codeClass; // FIXME: DO NOT DO THIS (NO mATCHER)
			}
		}

		if (ret != null) {
			java.lang.System.out.println(String.format(
				"%s mapped to %s",
				code, ret.toString()
			));
		} else {
			java.lang.System.out.println(String.format(
				"code %s out of range",
				code
			));
		}

		return ret;
	}

	/**
	 * This is the main entrypoint which is called with the name of the method the
	 * user requested to call.  A JSON structure is returned.
	 * @param methodName
	 */
	@Override
	public JSONObject call(String methodName, Map<String, String> methodParams) {
		JSONObject jsonObject = new JSONObject();
		if (methodName.equals("validate")) {
			//return userValidate(jsonObject);
		} else if (methodName.equals("class")) {
			//return userClass(jsonObject);
		} else if (methodName.equals("lookup")) {
			return userLookup(jsonObject, methodParams);
		}
		return null;
	}

	public JSONObject userLookup(JSONObject output, Map<String, String> methodParams) {
		List<String> boundParams;
		String code = this.detaintAndResolve(methodParams.get("code"));

		if (code == null) {
			output = this.buildErrorForUser(output, ExitCodes.MISSING);
			return output;
		} else {
			boundParams = new ArrayList<String>(1);
			boundParams.add(code);
		}

		try {
			ResultSet rs = this.owner.getHamDatabase().query("SELECT meaningTx, meaningRx FROM qcodes WHERE code = ?", boundParams);
			if (rs.next()) {
				Map<String, String> data = new HashMap<String, String>(2);
				data.put("tx", rs.getString("meaningTx"));
				data.put("rx", rs.getString("meaningRx"));
				//data.put("class", this.findCodeClass(code)); FIXME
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

	@Override
	public void init(Server server) {
		super.init(server);
		this.userMethodMap.put("validate", null);
		this.userMethodMap.put("class", null);
		this.userMethodMap.put("lookup", null);
	}
}
