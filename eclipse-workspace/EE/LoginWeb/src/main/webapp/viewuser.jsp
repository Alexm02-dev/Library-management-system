<%@ page import="java.util.*, com.LoginWeb.ViewUsers" %>
<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>View Users</title>

<!-- SAME bootstrap path as librarianhome.html -->
<link rel="stylesheet" href="bootstrap.min.css"/>
<script src="jquery.min.js"></script>
<script src="bootstrap.min.js"></script>

<style>
    #bs-example-navbar-collapse-1 {
        background: linear-gradient(to top left, red, blue);
    }

    body, html {
        height: 100%;
        margin: 0;
        font-family: Arial;
    }

    table {
        width: 95%;
        margin: auto;
        margin-top: 20px;
        border-collapse: collapse;
        background: white;
    }

    th, td {
        border: 1px solid #444;
        padding: 10px;
        text-align: center;
    }

    th {
        background-color: #333;
        color: white;
    }
</style>
</head>
<body>

<!-- NAVBAR (same as librarianhome.html) -->
<nav class="navbar navbar-inverse">
  <div class="container">
  
    <div class="navbar-header">
      <button type="button" class="navbar-toggle collapsed" data-toggle="collapse" 
        data-target="#bs-example-navbar-collapse-1" aria-expanded="false">
        <span class="sr-only">Toggle navigation</span>
        <span class="icon-bar"></span>
        <span class="icon-bar"></span>
        <span class="icon-bar"></span>
      </button>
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

        <!-- FIXED: Correct JSP name -->
        <li><a href="ViewUsers">View Users</a></li>

        <li><a href="LogoutLibrarian">Logout</a></li>

      </ul>
    </div>

  </div>
</nav>

<h2 style="text-align:center; margin-top:20px;">All Registered Users</h2>

<!-- TABLE DISPLAY -->
<table>
    <tr>
        <th>Roll No</th>
        <th>Name</th>
        <th>Branch</th>
        <th>Year</th>
        <th>Address</th>
        <th>Email</th>
        <th>Phone</th>
        <th>Username</th>
        <th>Role</th>
    </tr>

    <%
        List<ViewUsers> list = (List<ViewUsers>) request.getAttribute("userlist");
        if(list != null){
            for(ViewUsers u : list){
    %>

    <tr>
        <td><%= u.getRno() %></td>
        <td><%= u.getName() %></td>
        <td><%= u.getBranch() %></td>
        <td><%= u.getYear() %></td>
        <td><%= u.getAddress() %></td>
        <td><%= u.getEmail() %></td>
        <td><%= u.getPhone() %></td>
        <td><%= u.getUsername() %></td>
        <td><%= u.getRole() %></td>
    </tr>

    <% 
            }
        }
    %>

</table>

</body>
</html>
