<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Admin Home</title>
</head>
<body>
<h1>Admin Home</h1>

<!-- Form thêm mới -->
<form action="${pageContext.request.contextPath}/admin/category/add" method="post">
    <input type="text" name="name" placeholder="New Category" required/>
    <input type="text" name="icons" placeholder="Icon (optional)"/>
    <button type="submit">Add</button>
</form>

<hr/>

<!-- Danh sách Category -->
<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>Icon</th>
        <th>User</th>
        <th>Action</th>
    </tr>
    <c:forEach var="c" items="${categories}">
        <tr>
            <td>${c.cateId}</td>
            <td>${c.cateName}</td>
            <td>${c.icons}</td>
            <td>${c.user.username}</td>
            <td>
                <!-- Nút Edit -->
                <form action="${pageContext.request.contextPath}/admin/category/edit" method="get" style="display:inline;">
                    <input type="hidden" name="id" value="${c.cateId}"/>
                    <button type="submit">Edit</button>
                </form>

                <!-- Nút Delete -->
                <form action="${pageContext.request.contextPath}/admin/category/delete" method="post" style="display:inline;">
                    <input type="hidden" name="id" value="${c.cateId}"/>
                    <button type="submit" onclick="return confirm('Xóa category này?')">Delete</button>
                </form>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
