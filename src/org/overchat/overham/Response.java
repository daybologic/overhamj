package org.overchat.overham;

public class Response {

	public Response(final Boolean success) {
		this.success = success;
		this.what = null;
	}

	/**
	 * Note that what only makes sense when success is false.
	 */
	public Response(final Boolean success, final String what) {
		this.success = success;
		this.what = what;

		if (success && what != null) {
			throw new RuntimeException("Response what should not be unsed in the case of success");
		}
	}

	public final Boolean success;
	public final String what;
}
