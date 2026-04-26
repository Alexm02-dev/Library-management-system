<%@ page import="java.util.*, com.LoginWeb.*" %>

<h2>Book Requests</h2>

<table border="1" cellpadding="6">
    <tr>
        <th>Request ID</th>
        <th>Student ID</th>
        <th>Book ID</th>
        <th>Date</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

<%
List<RequestBean> list = RequestDao.getAllRequests();
for(RequestBean r : list){
%>

<tr>
    <td><%= r.getRequestId() %></td>
    <td><%= r.getStudentId() %></td>
    <td><%= r.getBookId() %></td>
    <td><%= r.getDate() %></td>
    <td><%= r.getStatus() %></td>
    <td>
        <% if(r.getStatus().equals("PENDING")) { %>
            <a href="ApproveRequest?requestid=<%= r.getRequestId() %>">Approve</a> |
            <a href="RejectRequest?requestid=<%= r.getRequestId() %>">Reject</a>
        <% } else { %>
            <b><%= r.getStatus() %></b>
        <% } %>
    </td>
</tr>

<%
}
%>
</table>
