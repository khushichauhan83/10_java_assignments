<%

String id = request.getParameter("id");
String name = request.getParameter("name");

%>

<h3>Update Category</h3>

<form action="<%=request.getContextPath()%>/CategoryServlet" method="post">

<input type="hidden" name="action" value="update">

<input type="hidden" name="id" value="<%=id%>">

Category Name :

<input type="text" name="category_name" value="<%=name%>">

<br><br>

<input type="submit" value="Update Category">

</form>