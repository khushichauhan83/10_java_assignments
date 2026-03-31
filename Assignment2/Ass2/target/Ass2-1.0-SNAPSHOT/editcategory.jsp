<%-- 
    Document   : editcategory
    Created on : 29-Jan-2026, 11:00:14 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>edit category Page</title>
    </head>
    <body>
         <h2>Edit Category</h2>

<form method="post" action="EditCategory">

    <input type="hidden" name="id" value="${id}">

    Category Name:<br>
    <input type="text" name="name" value="${name}" required><br><br>

    

    <input type="submit" value="Update Category">
</form>

<br>
<a href="DisplayCategory">Back</a>
    </body>
</html>
