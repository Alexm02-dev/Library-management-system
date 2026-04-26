<%@ page import="java.util.*, com.LoginWeb.*" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Book Requests</title>

<link rel="stylesheet" href="bootstrap.min.css"/>
<script src="jquery.min.js"></script>
<script src="bootstrap.min.js"></script>

<style>
    /* Exact same CSS from your View Users page */
    #bs-example-navbar-collapse-1 { background: linear-gradient(to top left,red,blue); }
    body, html { height: 100%; margin: 0; }
    .bg {
        background-image: url("https://w0.peakpx.com/wallpaper/383/188/HD-wallpaper-white-book-page-with-black-background.jpg");
        height: 100%; background-position: center; background-repeat: no-repeat; background-size: cover; filter: blur(1px);
        position: fixed; width: 100%; z-index: -1; /* Fixed so table scrolls over it */
    }
    table { width: 90%; margin: auto; border-collapse: collapse; margin-top: 20px; font-family: Arial; background: white; position: relative; z-index: 1; }
    th, td { border: 1px solid #444; padding: 10px; text-align: center; }
    th { background-color: #333; color: white; }
    h2 { position: relative; z-index: 1; color: white; text-shadow: 2px 2px 4px #000; }
</style>
</head>

<body>

<div class="bg"></div>

<nav class="navbar navbar-inverse">
  <div class="container">
    <div class="navbar-header">
      <a class="navbar-brand">Librarian Portal</a>
    </div>
    <div class="collapse navbar-collapse" id="bs-example-navbar-collapse-1">
      <ul class="nav navbar-nav">
        <li><a href="librarianhome.html">Home</a></li>
        <li><a href="AddBookForm">Add Book</a></li>
        <li><a href="ViewBooks">View Books</a></li>
        <li><a href="IssueBookForm">Issue Book</a></li>
        <li><a href="ViewIssuedBook">View Issued Book</a></li>
        <li><a href="ReturnBookForm">Return Book</a></li>
        <li><a href="ViewBookFine">Fine Section</a></li>
        <li><a href="ViewUsers">View Users</a></li> <li class="active"><a href="ViewBookRequests">View Book Requests</a></li> <li><a href="LogoutLibrarian">Logout</a></li>
      </ul>
    </div>
  </div>
</nav>

<h2 style="text-align:center; margin-top:20px;">Student Book Requests</h2>

<table>
    <tr>
        <th>Request ID</th>
        <th>Student ID</th>
        <th>Book ID</th>
        <th>Date</th>
        <th>Status</th>
        <th>Action</th>
    </tr>

<%
    // Fetching the list from your RequestDao
    List<RequestBean> list = RequestDao.getAllRequests();
    for(RequestBean r : list){
%>
    <tr>
        <td><%= r.getRequestId() %></td>
        <td><%= r.getStudentId() %></td>
        <td><%= r.getBookId() %></td>
        <td><%= r.getDate() %></td>
        <td><b><%= r.getStatus() %></b></td>
        <td>
            <% if(r.getStatus().equals("PENDING")) { %>
                <a href="ApproveRequest?requestid=<%= r.getRequestId() %>" class="btn btn-xs btn-success">Approve</a>
                <a href="RejectRequest?requestid=<%= r.getRequestId() %>" class="btn btn-xs btn-danger">Reject</a>
            <% } else { %>
                Processed
            <% } %>
        </td>
    </tr>
<%
    }
%>
</table>

</body>
</html>