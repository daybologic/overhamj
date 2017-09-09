package org.overchat.overham;

import java.io.IOException;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.ServletRequest;
import javax.servlet.ServletResponse;
import javax.servlet.http.HttpServletResponse;

import spark.servlet.SparkFilter;

public class ServerFilter extends SparkFilter {

	@Override
	public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {

		// for (Map.Entry<String, String> entry : mimeMapping.entrySet()) {
		((HttpServletResponse) response).setHeader("Content-Type", "dummy");
		// }
		super.doFilter(request, response, chain);
	}

}
