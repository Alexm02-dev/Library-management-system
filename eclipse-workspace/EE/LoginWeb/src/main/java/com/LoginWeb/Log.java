package com.LoginWeb;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/Log")
public class Log extends HttpServlet {

    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Get form data
        String uname = request.getParameter("uname");
        String pwd = request.getParameter("pwd");

        // Create DB object
        Database db = new Database();

        // Get role from database
        String role = db.checkUser(uname, pwd);

        // Check login
        if (role != null) {

            // Create session
            HttpSession session = request.getSession();
            session.setAttribute("uname", uname);
            session.setAttribute("role", role);

            // Redirect based on role
            if (role.equalsIgnoreCase("admin")) {
                response.sendRedirect("navlibrarian.html");
            } else if (role.equalsIgnoreCase("student")) {
                response.sendRedirect("navstudent.html");
            } else {
                // Unknown role
                response.sendRedirect("login.jsp");
            }

        } else {
            // Invalid login
            response.sendRedirect("login.jsp?error=invalid");
        }
    }
}