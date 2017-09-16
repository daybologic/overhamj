package org.overchat.overham.module;

import java.io.InputStream;

public class ReturnData {

	public ReturnData(final InputStream inputStream, final String fileName) {
		this.inputStream = inputStream;
		this.fileName = fileName;
	}

	/** Binary data returned from a module call */
	public InputStream inputStream;

	/** Filename when downloading data from a module call */
	public String fileName;
}
