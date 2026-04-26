package com.LoginWeb;

import java.io.IOException;
import java.util.List;
import javax.servlet.*;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

@WebServlet("/ViewBookRequests")
public class ViewBookRequestsServlet extends HttpServlet {

	protected void doGet(HttpServletRequest request, HttpServletResponse response)
			throws ServletException, IOException {

		List<RequestBean> list = RequestDao.getAllRequests();
		request.setAttribute("requestList", list);
		request.getRequestDispatcher("viewbookrequests.jsp").forward(request, response);
	}
}
