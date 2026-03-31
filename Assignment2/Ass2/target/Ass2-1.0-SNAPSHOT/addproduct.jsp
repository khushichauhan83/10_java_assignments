<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<!DOCTYPE html>
<html>
<head><title>Add Product</title></head>
<body>

<h2>Add Product (Admin)</h2>

<form action="AddProduct" method="post" enctype="multipart/form-data">

    Name: <input type="text" name="name" required><br><br>
    Price: <input type="number" step="0.01" name="price" required><br><br>
    Unit: <input type="text" name="unit" required><br><br>
    Discount: <input type="number" step="0.01" name="discount" value="0"><br><br>
    Stock: <input type="number" name="stock" value="0"><br><br>

    Image: <input type="file" name="image" required><br><br>

    Category:
    <select name="category_id" required>
        <option value="">--Select--</option>
        <c:forEach var="c" items="${categories}">
            <option value="${c.id}">${c.name}</option>
        </c:forEach>
    </select><br><br>

    <input type="submit" value="Add Product">
</form>

</body>
</html>
