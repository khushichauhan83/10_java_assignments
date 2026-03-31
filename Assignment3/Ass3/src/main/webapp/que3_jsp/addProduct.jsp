<%@ page import="java.util.*" %>
<%@ page import="com.mycompany.ass3.que3.Category" %>

<h3>Add Product</h3>

<form action="<%=request.getContextPath()%>/ProductServlet" method="post">

Product Name:
<input type="text" name="product_name"><br><br>

Price:
<input type="text" name="price"><br><br>

Stock:
<input type="text" name="stock"><br><br>

Category:

<select name="category_id">

<%
List<Category> list = (List<Category>)request.getAttribute("categoryList");

if(list != null){
    for(Category c : list){
%>

<option value="<%=c.getId()%>">
<%=c.getName()%>
</option>

<%
    }
}
%>

</select>

<br><br>

<input type="submit" value="Add Product">

</form>