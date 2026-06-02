package com.adil.servlet;

import java.io.IOException;
import java.io.PrintWriter;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.http.HttpSession;

@WebServlet("/firsturl")
public class FirstServlet extends HttpServlet {

	private static final long serialVersionUID = 1L;

	public void doGet(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		PrintWriter out = response.getWriter();
		response.setContentType("text/html");

		// read form data
		String name = request.getParameter("pname");
		String fname = request.getParameter("fname");
		String addrs = request.getParameter("address");
		String ms = request.getParameter("ms");

		// create session object for current request
		HttpSession session = request.getSession();

		// keep data in session attributes
		session.setAttribute("name", name);
		session.setAttribute("fname", fname);
		session.setAttribute("addrs", addrs);
		session.setAttribute("ms", ms);

		// generate dynamic form based on ms status

		if (ms.equalsIgnoreCase("married")) {

			out.println("<form action=" + response.encodeRedirectURL("secondurl") + "method='post'>");
			out.println("<table align='center' bgcolor='pink'>");
			out.println("<tr><td>spouse name :</td><td><input type='text' name='f2t1'></td></tr>");
			out.println("<tr><td>No of kids :</td><td><input type='text' name='f2t1'></td></tr>");
			out.println(
					"<tr><td><input type='submit' value='register'></td><td><input type='submit' value='cancel'></td></tr>");
			out.println("</table>");

			out.println("</form>");

		}

		else {
			out.println("<form action=" + response.encodeRedirectURL("secondurl") + "method='post'>");
			out.println("<table align='center' bgcolor='pink'>");
			out.println("<tr><td>why do you want to marry :</td><td><input type='text' name='f2t1'></td></tr>");
			out.println("<tr><td>when do u want to marry :</td><td><input type='text' name='f2t2'></td></tr>");
			out.println(
					"<tr><td><input type='submit' value='register'></td><td><input type='submit' value='cancel'></td></tr>");
			out.println("</table>");

			out.println("</form>");
		}
		out.println("<br><br><b>Session id::" + session.getId() + "</b>");
		// close stream
		out.close();

	}

	public void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {

		doGet(request, response);

	}

}
