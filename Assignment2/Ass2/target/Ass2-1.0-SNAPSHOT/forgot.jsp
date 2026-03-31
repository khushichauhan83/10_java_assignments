<%-- 
    Document   : forgot
    Created on : 21-Jan-2026, 9:33:43 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
    </head>
    <body>
            <h2>Forgot Password</h2>

<form action="Forgot" method="post">
    Login ID:
    <input type="text" name="login_id" required>
    <br><br>

    New Password:
    <input type="password" name="password" required>
    <br><br>

    <input type="submit" value="Reset Password">
</form>

<p style="color:green;">
    <%= request.getAttribute("msg") == null ? "" : request.getAttribute("msg") %>
</p>

<p style="color:red;">
    <%= request.getAttribute("msg2") == null ? "" : request.getAttribute("msg2") %>
</p>

    </body>
</html>
