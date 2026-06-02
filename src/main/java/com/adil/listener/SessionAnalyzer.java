package com.adil.listener;

import jakarta.servlet.ServletContext;
import jakarta.servlet.annotation.WebListener;
import jakarta.servlet.http.HttpSessionEvent;
import jakarta.servlet.http.HttpSessionListener;
import java.util.Date;

@WebListener
public class SessionAnalyzer implements HttpSessionListener {
	
	private long start,end;
	private int a = 100;
	
	public SessionAnalyzer() {
		 System.out.println("SessionAnalyzer:0 param constructor");
	}
	
	public void sessionCreated(HttpSessionEvent sc) {
		//
		start = System.currentTimeMillis();
	    System.out.println("Session Started at :"+ new Date());
	    
	    //get access to ServletContext object.
	     ServletContext servletContext = sc.getSession().getServletContext();
	     servletContext.log("Session Started at :"+ new Date());
		
	}
	
	public void sessionDestroyed(HttpSessionEvent sc) {
		
		end = System.currentTimeMillis();
	    System.out.println("Session Ended at :"+ new Date());
	    
	    //get access to ServletContext object.
	     ServletContext servletContext = sc.getSession().getServletContext();
	     servletContext.log("Session End at :"+ new Date());
	     System.out.println("Session duration :"+(end-start)+"ms");
	     servletContext.log("Session duration :"+(end-start)+"ms");
	}

}
