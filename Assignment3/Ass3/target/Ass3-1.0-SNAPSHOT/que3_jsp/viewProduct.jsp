<%@ page import="java.util.*" %>
<%@ page import="com.mycompany.ass3.que3.Product" %>

<h3>Product List</h3>

<%
List<Product> list = (List<Product>)request.getAttribute("productList");
%>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Price</th>
<th>Stock</th>
<th>Category ID</th>
<th>Update</th>
<th>Delete</th>
</tr>

<%

if(list != null){
for(Product p : list){
%>

<tr>

<td><%=p.getId()%></td>
<td><%=p.getName()%></td>
<td><%=p.getPrice()%></td>
<td><%=p.getStock()%></td>
<td><%=p.getCategoryId()%></td>

<td>

<a href="que3_jsp/editProduct.jsp?id=<%=p.getId()%>&name=<%=p.getName()%>&price=<%=p.getPrice()%>&stock=<%=p.getStock()%>&cid=<%=p.getCategoryId()%>">
Update
</a>

</td>

<td>

<form action="<%=request.getContextPath()%>/ProductServlet" method="post">

<input type="hidden" name="action" value="delete">

<input type="hidden" name="id" value="<%=p.getId()%>">

<input type="submit" value="Delete">

</form>

</td>


</tr>

<%
}
}
%>

</table>