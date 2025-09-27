<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>

<html>
<head>
    <title>Admin Home</title>
</head>
<body>
<h1>Admin Home</h1>

<!-- Form thêm mới Category -->
<form action="${pageContext.request.contextPath}/admin/home" method="post">
    <input type="hidden" name="action" value="add"/>
    <input type="text" name="name" placeholder="New Category" required/>
    <button type="submit">Add</button>
</form>

<hr/>

<!-- Danh sách Category -->
<table border="1" cellpadding="5" cellspacing="0">
    <tr>
        <th>ID</th>
        <th>Name</th>
        <th>User</th>
        <th>Action</th>
    </tr>
    <c:forEach var="c" items="${categories}">
        <tr>
            <td>${c.id}</td>
            <td>${c.name}</td>
            <td>
                <c:if test="${c.user != null}">
                    ${c.user.username}
                </c:if>
            </td>
            <td>
                <!-- Nút Edit -->
                <a href="${pageContext.request.contextPath}/admin/home?action=edit&id=${c.id}">Edit</a>
                <!-- Nút Delete -->
                <a href="${pageContext.request.contextPath}/admin/home?action=delete&id=${c.id}"
                   onclick="return confirm('Xóa category này?')">Delete</a>
            </td>
        </tr>
    </c:forEach>
</table>

</body>
</html>
