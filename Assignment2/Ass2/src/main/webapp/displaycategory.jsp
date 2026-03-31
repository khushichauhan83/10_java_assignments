<%-- 
    Document   : displaycategory
    Created on : 28-Jan-2026, 9:24:14 am
    Author     : root
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>

<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>display category Page</title>
    </head>
    <body>
        <h2>📂Category List (Admin)</h2>

<table border="1" cellpadding="10">
    <tr>
        <th>ID</th>
        <th>Category Name</th>
        
        <th>Update</th>
        <th>Delete</th>
    </tr>

<c:forEach var="c" items="${categories}">
    <tr>
        <td>${c.id}</td>
        <td>${c.name}</td>
        
        <td>
            
            <a href="EditCategory?id=${c.id}">
                Update
            </a>
      
        </td>

        <td>
           
            <a href="DeleteCategory?id=${c.id}"
               onclick="return confirm('Are you sure?')">
                Delete
            </a>
       
        </td>
    </tr>
</c:forEach>

</table>

<br>
<a href="adminhome.jsp">Back to Admin Dashboard</a>
    </body>
</html>
