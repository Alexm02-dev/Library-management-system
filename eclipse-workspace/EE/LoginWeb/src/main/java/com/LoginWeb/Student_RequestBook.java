package com.LoginWeb;

import java.io.IOException;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Student_RequestBook")
public class Student_RequestBook extends HttpServlet {

    protected void doGet(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

    	HttpSession session = req.getSession(false);

    	if (session == null || session.getAttribute("studentId") == null) {
    	    resp.sendRedirect("login.jsp");
    	    return;
    	}
    	System.out.println("SESSION = " + session);
    	System.out.println("studentId = " + session.getAttribute("studentId"));

        int studentId = (Integer) session.getAttribute("studentId");

        String bookId = req.getParameter("id");

        int status = RequestDao.addRequest(studentId, bookId);

        if (status > 0) {
            resp.sendRedirect("requestsuccess.jsp");
        } else {
            resp.sendRedirect("requestfail.jsp");
        }
    }
}
