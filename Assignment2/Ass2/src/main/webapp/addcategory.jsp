<%-- 
    Document   : addcategory
    Created on : 28-Jan-2026, 9:16:56 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>add category Page</title>
    </head>
    <body>
        <h2>Add Category (Admin)</h2>

<form method="post" action="AddCategory">

    Category Name:<br>
    <input type="text" name="category_name" required><br><br>

    Parent Category ID (optional):<br>
    <input type="text" name="parent_category_id"><br><br>

    <input type="submit" value="Add Category">

</form>

<p style="color:green;">${msg}</p>
<p style="color:red;">${error}</p>
<br>

<a href="DisplayCategory">Display category</a>
<br>
<a href="adminhome.jsp">Back to Admin Dashboard</a>
    </body>
</html>
