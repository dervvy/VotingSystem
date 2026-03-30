<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Вопросы голосования</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Список вопросов</h2>
    <a href="${pageContext.request.contextPath}/admin/questions/new" class="btn btn-primary mb-3">Добавить вопрос</a>
    <table class="table table-striped">
        <thead>
        <tr><th>ID</th><th>Голосование</th><th>Содержание</th><th>Дата голосования</th><th>Действия</th></tr>
        </thead>
        <tbody>
        <c:forEach items="${questions}" var="q">
            <tr>
                <td>${q.id}</td>
                <td>${q.voteId}</td>
                <td>${q.content}</td>
                <td>${q.dateVote}</td>
                <td>
                    <a href="${pageContext.request.contextPath}/admin/questions/edit?id=${q.id}" class="btn btn-sm btn-warning">Редактировать</a>
                    <form action="${pageContext.request.contextPath}/admin/questions/delete" method="post" style="display:inline">
                        <input type="hidden" name="id" value="${q.id}">
                        <button type="submit" class="btn btn-sm btn-danger" onclick="return confirm('Удалить вопрос?')">Удалить</button>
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