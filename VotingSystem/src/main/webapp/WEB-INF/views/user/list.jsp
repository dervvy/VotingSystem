<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Список голосующих</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Список голосующих</h2>
    <a href="${pageContext.request.contextPath}/admin/users/new" class="btn btn-primary mb-3">Добавить пользователя</a>
    <table class="table table-striped">
        <thead>
        <tr><th>ID</th><th>Фамилия</th><th>Имя</th><th>Email</th><th>Телефон</th><th>Статус</th><th>Действия</th><th>Результаты</th></td>
        </thead>
        <tbody>
        <c:forEach items="${users}" var="u">
            <tr>
                <td>${u.id}</td>
                <td>${u.lastName}</td>
                <td>${u.firstName}</td>
                <td>${u.email}</td>
                <td>${u.phone}</td>
                <td>${u.status}</td>	
                    <td>
    <a href="${pageContext.request.contextPath}/admin/users/edit?id=${u.id}" class="btn btn-sm btn-warning">Редактировать</a>
    <form action="${pageContext.request.contextPath}/admin/users/delete" method="post" style="display:inline">
        <input type="hidden" name="id" value="${u.id}">
        <button type="submit" class="btn btn-sm btn-danger" onclick="return confirm('Удалить пользователя?')">Удалить</button>
    </form>
</td>
<td>
    <a href="${pageContext.request.contextPath}/admin/users/results?userId=${u.id}" class="btn btn-sm btn-info">Результаты</a>
</td>
             </tr>
        </c:forEach>
        </tbody>
    </table>
    <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">На главную</a>
</div>
</body>
</html>