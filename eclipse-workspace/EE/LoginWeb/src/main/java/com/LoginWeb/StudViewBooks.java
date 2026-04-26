package com.LoginWeb;

import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/StudViewBooks")
public class StudViewBooks extends HttpServlet {

    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        response.setContentType("text/html");
        PrintWriter out = response.getWriter();

        request.getRequestDispatcher("navstudent.html").include(request, response);

        out.println("<div class='container'>");
        out.println("<h2>Available Books (Student)</h2>");

        List<BookBean> list = BookDao.view();

        out.println("<table class='table table-bordered'>");
        out.println("<tr><th>ID</th><th>Name</th><th>Author</th><th>Qty</th><th>Action</th></tr>");

        for (BookBean bean : list) {
            out.println("<tr>");

            out.println("<td>" + bean.getBookID() + "</td>");
            out.println("<td>" + bean.getName() + "</td>");
            out.println("<td>" + bean.getAuthor() + "</td>");
            out.println("<td>" + bean.getQuantity() + "</td>");

            // STUDENT ACTION
            out.println("<td><a class='btn btn-primary btn-sm' href='RequestBook?id=" 
                + bean.getBookID() + "'>Request</a></td>");

            out.println("</tr>");
        }

        out.println("</table>");
        out.println("</div>");

        request.getRequestDispatcher("footer.html").include(request, response);
    }
}