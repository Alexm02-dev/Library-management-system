package com.LoginWeb;

import java.io.IOException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/RejectRequest")
public class RejectRequest extends HttpServlet {

	protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
		int id = Integer.parseInt(req.getParameter("requestid"));
		RequestDao.updateStatus(id, "REJECTED");
		resp.sendRedirect("viewbookrequests.jsp");
	}
}
