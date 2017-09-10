package org.overchat.overham.config;

import java.io.IOException;
import java.io.InputStream;

import org.ini4j.Ini;
import org.ini4j.InvalidFileFormatException;
import org.ini4j.Profile.Section;

public class Configuration {

	private Ini config;
	private static final String CONF_FILE = "/overhamj.ini";

	public Configuration() {
		readConfig();
	}

	private InputStream getconfigInputStream(final String fileName) {
		java.lang.System.out.println("Opening resource " + fileName);
		return getClass().getResourceAsStream(fileName);
	}

	protected void readConfig() throws ConfigurationException {
		try {
			String fileError = "";
			InputStream configFile = getconfigInputStream(CONF_FILE);
			if (configFile != null) {
				config = new Ini(configFile);
				if (config.isEmpty()) {
					fileError = "empty";
				}
				configFile.close();
			} else {
				fileError = "not found";
			}
			if (!fileError.isEmpty()) {
				throw new ConfigurationException("Config file " + CONF_FILE + " " + fileError + "!");
			}
		} catch (InvalidFileFormatException e) {
			throw new ConfigurationException("Config file " + CONF_FILE + " was invalid!", e);
		} catch (IOException e) {
			throw new ConfigurationException("IO error reading configuration file \"" + CONF_FILE + "\"", e);
		}
	}

	/**
	 * Retrieve a specific named section from the configuration file.
	 *
	 * @param section
	 *            The name of the section to retrieve.
	 * @return Will return a ConfigurationSection object. If the section does not exist,
	 *         a dummy object is return, i.e. this function will never return null.
	 */
	public Section getSection(String section) throws ConfigurationException {
		Section s = this.config.get(section);
		if (s == null) {
			throw new ConfigurationException("Section [" + section + "] is missing");
		}

		return s;
	}
}
