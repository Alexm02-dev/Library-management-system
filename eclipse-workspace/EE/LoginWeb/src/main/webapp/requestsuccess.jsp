<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <title>Request Successful</title>
    <link rel="stylesheet" href="bootstrap.min.css">
    <style>
        body { background-color: #f8f9fa; }
        .success-card { margin-top: 100px; text-align: center; padding: 40px; }
    </style>
</head>
<body>

    <jsp:include page="navstudent.html" />

    <div class="container">
        <div class="row justify-content-center">
            <div class="col-md-6 success-card shadow bg-white">
                <h1 class="text-success">✔ Success!</h1>
                <p class="lead">Your book request has been submitted successfully.</p>
                <hr>
                <p>The librarian will review your request shortly.</p>
                <a href="studenthome.jsp" class="btn btn-primary">Back to Home</a>
            </div>
        </div>
    </div>

</body>
</html>