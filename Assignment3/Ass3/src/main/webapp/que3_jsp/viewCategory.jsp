<%@ page import="java.util.*" %>
<%@ page import="com.mycompany.ass3.que3.Category" %>

<h3>Category List</h3>

<%
List<Category> list = (List<Category>)request.getAttribute("categoryList");
%>

<table border="1">

<tr>
<th>ID</th>
<th>Name</th>
<th>Update</th>
<th>Delete</th>
</tr>

<%

if(list!=null && list.size()>0){

for(Category c : list){

%>

<tr>

<td><%=c.getId()%></td>
<td><%=c.getName()%></td>

<!-- UPDATE BUTTON -->
<td>

<a href="que3_jsp/editCategory.jsp?id=<%=c.getId()%>&name=<%=c.getName()%>">
Update
</a>

</td>

<!-- DELETE BUTTON -->
<td>

<form action="<%=request.getContextPath()%>/CategoryServlet" method="post">

<input type="hidden" name="action" value="delete">

<input type="hidden" name="id" value="<%=c.getId()%>">

<input type="submit" value="Delete">

</form>

</td>

</tr>

<%

}

}else{

%>

<tr>
<td colspan="4">No categories found</td>
</tr>

<%

}

%>

</table>