<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>

<html>
<head>
    <title>Manager Home</title>
</head>
<body>
<h1>Manager Home</h1>

<form action="add" method="post">
    <input type="text" name="name" placeholder="New Category"/>
    <button type="submit">Add</button>
</form>

<ul>
    <c:forEach var="c" items="${categories}">
        <li>${c.name}</li>
    </c:forEach>
</ul>
</body>
</html>
