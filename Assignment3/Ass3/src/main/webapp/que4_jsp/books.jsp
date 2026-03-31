<%@page import="java.util.*"%>
<%@page import="com.mycompany.ass3.que4.Book"%>

<h2>Book Shop</h2>

<%
List<Book> list=(List<Book>)request.getAttribute("bookList");
%>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Price</th>
<th>Add</th>
</tr>

<%

if(list!=null && list.size()>0){

for(Book b:list){

%>

<tr>

<td><%=b.getId()%></td>
<td><%=b.getName()%></td>
<td><%=b.getPrice()%></td>

<td>

<form action="<%=request.getContextPath()%>/BookServlet" method="post">

<input type="hidden" name="book_id" value="<%=b.getId()%>">

<input type="submit" value="Add To Cart">

</form>

</td>

</tr>

<%

}

}else{

%>

<tr>
<td colspan="4">No Books Available</td>
</tr>

<%
}
%>

</table>

<br>

<a href="<%=request.getContextPath()%>/que4_jsp/cart.jsp">View Cart</a>