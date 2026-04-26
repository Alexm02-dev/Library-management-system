package com.LoginWeb;

import java.io.IOException;
import java.io.PrintWriter;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import javax.servlet.http.HttpSession;

@WebServlet("/StudentLogin")
public class StudentLogin extends HttpServlet {
	protected void doPost(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {
		response.setContentType("text/html");
		PrintWriter out = response.getWriter();

		out.print("<!DOCTYPE html>");
		out.print("<html>");
		out.println("<head>");
		out.println("<title>Student Section</title>");
		out.println("<link rel='stylesheet' href='bootstrap.min.css'/>");
		out.println("</head>");
		out.println("<body>");

		String uname = request.getParameter("uname");
		String password = request.getParameter("pwd");

		// Inside your StudentLogin.java - find the authentication block
		int rno = StudentDao.authenticate(uname, password); // Store the result in a variable

		if (rno > 0) {
			HttpSession session = request.getSession();
			session.setAttribute("uname", uname);
			session.setAttribute("studentId", rno); // CRITICAL: You must add this line!

			request.getRequestDispatcher("navstudent.html").include(request, response);
			request.getRequestDispatcher("studentbgimage.html").include(request, response);
		}

	}
}
