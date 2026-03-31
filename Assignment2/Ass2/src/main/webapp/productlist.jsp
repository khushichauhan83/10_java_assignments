<%@page contentType="text/html" pageEncoding="UTF-8"%>
<%@taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c"%>
<html>
<body>

<h2>Products</h2>

<c:forEach var="p" items="${products}">
<div style="border:1px solid #ccc; width:220px; float:left; margin:10px; padding:10px;">
    <img src="${pageContext.request.contextPath}/images/${p.image}"
         width="200" height="200"><br>
    <b>${p.name}</b><br>
    ₹ ${p.price} / ${p.unit}<br>

    <form action="AddToCart" method="post">
        <input type="hidden" name="product_id" value="${p.id}">
        <input type="submit" value="Add to Cart">
    </form>
</div>
</c:forEach>

<div style="clear:both"></div>

</body>
</html>
