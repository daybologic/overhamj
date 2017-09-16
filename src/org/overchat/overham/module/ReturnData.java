package org.overchat.overham.module;

import java.io.InputStream;

import org.overchat.overham.HTTPStatus;

public class ReturnData {

	public ReturnData(final InputStream inputStream, final String fileName, HTTPStatus httpStatus) {
		this.inputStream = inputStream;
		this.fileName = fileName;
		this.httpStatus = httpStatus;
	}

	public ReturnData(final InputStream inputStream, final String fileName) {
		this.inputStream = inputStream;
		this.fileName = fileName;
		this.httpStatus = new HTTPStatus(200, ExitCodes.SUCCESS);
	}

	/** Binary data returned from a module call */
	public final InputStream inputStream;

	/** Filename when downloading data from a module call */
	public final String fileName;

	/** HTTP error status */
	public final HTTPStatus httpStatus;
}
