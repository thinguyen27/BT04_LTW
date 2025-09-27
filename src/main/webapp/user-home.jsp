<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>
<head>
    <title>User Home</title>
</head>
<body>
<h1>User Home</h1>

<ul>
    <c:forEach var="c" items="${categories}">
        <li>${c.name}</li>
    </c:forEach>
</ul>

</body>
</html>
