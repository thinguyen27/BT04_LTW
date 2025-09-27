<%@ page contentType="text/html;charset=UTF-8" language="java" %>

<html>
<head>
    <title>Edit Category</title>
</head>
<body>
<h1>Edit Category</h1>

<form action="${pageContext.request.contextPath}/admin/home" method="post">
    <!-- xác định action update -->
    <input type="hidden" name="action" value="update"/>
    <!-- ID ẩn để biết category nào -->
    <input type="hidden" name="id" value="${cate.id}"/>

    <label for="name">Category Name:</label>
    <input type="text" id="name" name="name" value="${cate.name}" required/>

    <br/><br/>
    <button type="submit">Save</button>
    <a href="${pageContext.request.contextPath}/admin/home">Cancel</a>
</form>

</body>
</html>
