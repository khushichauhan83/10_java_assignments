<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head>
<title>Admin Products</title>
</head>
<body>

<h2>Admin Products</h2>
<a href="AddProduct">➕ Add Product</a><br><br>

<table border="1" cellpadding="10">
<tr>
    <th>Image</th>
    <th>Name</th>
    <th>Price</th>
    <th>Unit</th>
    <th>Stock</th>
    <th>Action</th>
</tr>

<c:forEach var="p" items="${products}">
<tr>
    <td>
        <img src="${pageContext.request.contextPath}/images/${p.image}"
             width="100" height="100">
    </td>
    <td>${p.name}</td>
    <td>${p.price}</td>
    <td>${p.unit}</td>
    <td>${p.stock}</td>
    <td>
        <a href="EditProduct?id=${p.id}">✏ Update</a> |
        <a href="DeleteProduct?id=${p.id}"
           onclick="return confirm('Delete product?')">🗑 Delete</a>
    </td>
</tr>
</c:forEach>

</table>

</body>
</html>
