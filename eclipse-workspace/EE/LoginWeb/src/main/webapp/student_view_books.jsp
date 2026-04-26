<%@ page import="java.util.*, com.LoginWeb.*" %>

<h2>Available Books</h2>

<table border="1" cellpadding="6">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Author</th>
        <th>Qty</th>
        <th>Action</th>
    </tr>

<%
List<BookBean> list = BookDao.view();
String sid = (String) session.getAttribute("studentid");
for(BookBean b : list){
%>
    <tr>
        <td><%= b.getBookID() %></td>
        <td><%= b.getName() %></td>
        <td><%= b.getAuthor() %></td>
        <td><%= b.getQuantity() %></td>
        <td>
            <a href="RequestBook?studentid=<%= sid %>&bookid=<%= b.getBookID() %>">
                <button>Request</button>
            </a>
        </td>
    </tr>
<%
}
%>
</table>
