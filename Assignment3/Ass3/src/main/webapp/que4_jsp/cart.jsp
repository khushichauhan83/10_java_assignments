<%@page import="java.util.*"%>
<%@page import="com.mycompany.ass3.que4.Book"%>

<h2>Shopping Cart</h2>

<%

HashMap<Integer,Book> cart =
(HashMap<Integer,Book>)session.getAttribute("cart");

double total=0;

if(cart==null || cart.size()==0){

%>

Cart is Empty

<%

}else{

%>

<table border="1">

<tr>
<th>Book Name</th>
<th>Price</th>
</tr>

<%

for(Book b:cart.values()){

total+=b.getPrice();

%>

<tr>

<td><%=b.getName()%></td>
<td><%=b.getPrice()%></td>

</tr>

<%

}

%>

<tr>
<td><b>Total Bill</b></td>
<td><b><%=total%></b></td>
</tr>

</table>

<%

}

%>

<br>

<a href="<%=request.getContextPath()%>/BookServlet">Back To Books</a>