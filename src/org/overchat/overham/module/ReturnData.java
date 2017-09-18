package org.overchat.overham.module;

import java.io.InputStream;

import org.overchat.overham.HTTPStatus;

import net.sf.json.JSONObject;

public class ReturnData {

	public ReturnData(JSONObject jsonOutput, HTTPStatus httpStatus) {
		this.inputStream = null;
		this.fileName = null;
		this.jsonOutput = jsonOutput;
		this.httpStatus = httpStatus;
	}

	public ReturnData(JSONObject jsonOutput) {
		this.inputStream = null;
		this.fileName = null;
		this.jsonOutput = jsonOutput;
		this.httpStatus = new HTTPStatus(200, ExitCodes.SUCCESS);
	}

	public ReturnData(final InputStream inputStream, final String fileName, HTTPStatus httpStatus) {
		this.inputStream = inputStream;
		this.fileName = fileName;
		this.jsonOutput = null;
		this.httpStatus = httpStatus;
	}

	public ReturnData(final InputStream inputStream, final String fileName) {
		this.inputStream = inputStream;
		this.fileName = fileName;
		this.jsonOutput = null;
		this.httpStatus = new HTTPStatus(200, ExitCodes.SUCCESS);
	}

	/** Binary data returned from a module call */
	public final InputStream inputStream;

	/** Filename when downloading data from a module call */
	public final String fileName;

	/** HTTP error status */
	public final HTTPStatus httpStatus;

	/** When returning JSON; note that this should have priority over inputStream and fileName */
	public final JSONObject jsonOutput;
}
