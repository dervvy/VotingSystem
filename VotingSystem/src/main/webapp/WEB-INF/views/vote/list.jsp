<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Список голосований</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Голосования</h2>
    <a href="${pageContext.request.contextPath}/admin/votes/new" class="btn btn-primary">Добавить голосование</a>
    <table class="table table-striped">
        <thead>
        <tr><th>ID</th><th>Тема</th><th>Дата начала</th><th>Дата окончания</th><th>Статус</th><th>Действия</th></tr>
        </thead>
        <tbody>
        <c:forEach items="${votes}" var="vote">
        <tr>
            <td>${vote.id}</td>
            <td>${vote.title}</td>
            <td>${vote.dateStart}</td>
            <td>${vote.dateFinish}</td>
            <td>${vote.status}</td>
            <td>
                <a href="${pageContext.request.contextPath}/admin/votes/${vote.id}" class="btn btn-info">Просмотр</a>
                <a href="${pageContext.request.contextPath}/admin/votes/edit?id=${vote.id}" class="btn btn-warning">Редактировать</a>
                <form action="${pageContext.request.contextPath}/admin/votes/delete" method="post" style="display:inline">
                    <input type="hidden" name="id" value="${vote.id}">
                    <button type="submit" class="btn btn-danger" onclick="return confirm('Удалить?')">Удалить</button>
                </form>
            </td>
        </tr>
        </c:forEach>
        </tbody>
    </table>
    <a href="${pageContext.request.contextPath}/" class="btn btn-secondary">На главную</a>
</div>
</body>
</html>