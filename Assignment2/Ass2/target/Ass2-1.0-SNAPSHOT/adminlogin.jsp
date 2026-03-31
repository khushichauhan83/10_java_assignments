<%-- 
    Document   : adminlogin
    Created on : 28-Jan-2026, 9:01:19 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>admin login Page</title>
    </head>
    <body>
        <h2>Admin Login</h2>

<form method="post" action="AdminLogin">
    Login ID:<br>
    <input type="text" name="login_id" required><br><br>

    Password:<br>
    <input type="password" name="password" required><br><br>

    <input type="submit" value="Login">
</form>

<p style="color:red;">${error}</p>
    </body>
</html>
