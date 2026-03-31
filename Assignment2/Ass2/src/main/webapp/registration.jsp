<%-- 
    Document   : registration
    Created on : 13-Jan-2026, 11:26:02 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
<head>
    <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
    <title>User Registration Page</title>
</head>
<body>

<h2>User Registration</h2>

<form action="Registration" method="post">

    Username:
    <input type="text" name="username" required><br><br>

    Login ID:
    <input type="text" name="login_id" required><br><br>

    Password:
    <input type="password" name="password" required><br><br>

    Password Question:
    <input type="text" name="password_question"><br><br>

    Password Answer:
    <input type="text" name="password_answer"><br><br>

    Email:
    <input type="email" name="email"><br><br>

    Phone:
    <input type="text" name="phone"><br><br>

    Address:
    <textarea name="address"></textarea><br><br>

    City:
    <input type="text" name="city"><br><br>

    State:
    <input type="text" name="state"><br><br>

    Country:
    <input type="text" name="country"><br><br>

    PIN:
    <input type="text" name="pin"><br><br>

    Date of Birth:
    <input type="date" name="dob"><br><br>
    
    
    <% if (request.getAttribute("captchaError") != null) { %>
    <p style="color:red; font-weight:bold;">
        <%= request.getAttribute("captchaError") %>
    </p>
<% } %>


   
   CAPTCHA:
<input type="text" name="user_captcha" required>

<span style="border:1px solid black; padding:5px; font-weight:bold;">
    <%= session.getAttribute("Chaptcha") %>
</span>


<a href="Chaptcha">Refresh</a>



    <input type="submit" value="Register">

</form>

</body>
</html>
