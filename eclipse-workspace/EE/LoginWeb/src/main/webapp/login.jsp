<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>

<!DOCTYPE html>
<html>
<head>
<meta charset="UTF-8">
<title>Library Login</title>

<style>
body {
    font-family: Arial;
    background: linear-gradient(to right, #1e3c72, #2a5298);
}

.box {
    width: 300px;
    margin: 100px auto;
    padding: 20px;
    background: white;
    border-radius: 10px;
}
</style>

</head>

<body>

<div class="box">
    <h2 style="text-align:center;">Library Login</h2>

    <form action="Log" method="post">

        <label>Username</label><br>
        <input type="text" name="uname" required><br><br>

        <label>Password</label><br>
        <input type="password" name="pwd" required><br><br>

        <input type="submit" value="Login" style="width:100%;">
    </form>

</div>

</body>
</html>