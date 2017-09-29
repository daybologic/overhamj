package org.overchat.overham.config;

public class ConfigurationException extends RuntimeException {
	private static final long serialVersionUID = 1L;

	public ConfigurationException(String msg) {
		super(msg);
	}

	public ConfigurationException(String msg, Exception cause) {
		super(msg, cause);
	}
}
