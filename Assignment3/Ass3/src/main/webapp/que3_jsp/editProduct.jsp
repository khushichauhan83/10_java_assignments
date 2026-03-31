<%
String id=request.getParameter("id");
String name=request.getParameter("name");
String price=request.getParameter("price");
String stock=request.getParameter("stock");
String cid=request.getParameter("cid");
%>

<h3>Update Product</h3>

<form action="<%=request.getContextPath()%>/ProductServlet" method="post">

<input type="hidden" name="action" value="update">

<input type="hidden" name="id" value="<%=id%>">

Product Name
<input type="text" name="product_name" value="<%=name%>"><br><br>

Price
<input type="text" name="price" value="<%=price%>"><br><br>

Stock
<input type="text" name="stock" value="<%=stock%>"><br><br>

Category ID
<input type="text" name="category_id" value="<%=cid%>"><br><br>

<input type="submit" value="Update Product">

</form>