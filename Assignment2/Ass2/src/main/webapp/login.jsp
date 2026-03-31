<%-- 
    Document   : login
    Created on : 13-Jan-2026, 11:42:52 am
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
        
        <h1>Login</h1>
        <br/>
        
     <form action="Login" method="post">

Login ID:
<input type="text" name="login_id"
       value="<%= request.getCookies() != null ?
       java.util.Arrays.stream(request.getCookies())
       .filter(c -> c.getName().equals("rememberLogin"))
       .map(c -> c.getValue())
       .findFirst().orElse("") : "" %>"
       required><br><br>

Password:
<input type="password" name="password" required><br><br>

<input type="checkbox" name="remember"> Remember Me<br><br>

<a href="forgot.jsp">Forgot Password?</a><br><br>

<% if (request.getAttribute("error") != null) { %>
    <p style="color:red;">
        <%= request.getAttribute("error") %>
    </p>
<% } %>


<input type="submit" value="Login">
</form>


        
        
    </body>
</html>
