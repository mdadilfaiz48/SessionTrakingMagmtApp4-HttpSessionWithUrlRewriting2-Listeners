package com.adil.servlet;

import jakarta.servlet.ServletContext;
import jakarta.servlet.ServletRequestEvent;
import jakarta.servlet.ServletRequestListener;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpServletRequest;

@WebListener
public class RequestAnalyzerListener implements ServletRequestListener {

	private long start, end;

	public void requestAnalyzerListener() {
		System.out.println("RequestAnalyzerListener : 0-param constructors");
	}

	public void requestInitialized(ServletRequestEvent sre) {

		System.out.println("RequestAnalyzerListener.requestInitialized()");
		start = System.currentTimeMillis();
	}

	public void requestDestroyed(ServletRequestEvent sre) {

		System.out.println("RequestAnalyzerListener.requestDestroyed()");
		end = System.currentTimeMillis();
		// Get ServletRequest object
		HttpServletRequest req = (HttpServletRequest) sre.getServletRequest();

		// Get ServletContext Object
		ServletContext sc = req.getServletContext();

		sc.log(req.getRequestURI() + "has taken" + (end - start) + "ms time to process the request");
		System.out.println(req.getRequestURI() + "has taken" + (end - start) + "ms time to process the request");
	}

}
