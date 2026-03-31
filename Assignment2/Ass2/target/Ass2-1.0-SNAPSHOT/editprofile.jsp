<%-- 
    Document   : editprofile
    Created on : 27-Jan-2026, 12:07:57 pm
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>edit Page</title>
    </head>
    <body>
      
        <h2>Edit Profile</h2>

<form method="post" action="${pageContext.request.contextPath}/EditProfile">

    Username:<br>
    <input type="text" name="username" value="${username}"><br><br>

    Email:<br>
    <input type="email" name="email" value="${email}"><br><br>

    Phone:<br>
    <input type="text" name="phone" value="${phone}"><br><br>

    Address:<br>
    <input type="text" name="address" value="${address}"><br><br>

    City:<br>
    <input type="text" name="city" value="${city}"><br><br>

    State:<br>
    <input type="text" name="state" value="${state}"><br><br>

    Country:<br>
    <input type="text" name="country" value="${country}"><br><br>

    Pin:<br>
    <input type="text" name="pin" value="${pin}"><br><br>

    DOB:<br>
    <input type="date" name="dob" value="${dob}"><br><br>

    <input type="submit" value="Update Profile">

</form>

<br>
<a href="${pageContext.request.contextPath}/Profile">Back to Profile</a>
        
    </body>
</html>
