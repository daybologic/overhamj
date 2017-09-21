package org.overchat.overham;

import org.overchat.overham.module.ExitCodes;

public class HTTPStatus {

	public HTTPStatus(final int code, final ExitCodes exitCode) {
		this.code = code;
		this.exitCode = exitCode;
	}

	/** HTTP error status */
	public final int code;

	/** Message sent with code, visible in some browsers */
	public final ExitCodes exitCode;

	public String formatMessage() {
		return String.format("%s:%d:\"%s\"", this.exitCode.name(), this.exitCode.ordinal(), this.exitCode.toString());
	}
}
