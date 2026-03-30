<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Просмотр вопроса</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Вопрос № ${question.id}</h2>
    <dl class="row">
        <dt class="col-sm-2">Голосование:</dt>
        <dd class="col-sm-10">${question.voteId}</dd>

        <dt class="col-sm-2">Содержание:</dt>
        <dd class="col-sm-10">${question.content}</dd>

        <dt class="col-sm-2">Дата голосования:</dt>
        <dd class="col-sm-10">${question.dateVote}</dd>
    </dl>
    <a href="${pageContext.request.contextPath}/admin/questions/edit?id=${question.id}" class="btn btn-warning">Редактировать</a>
    <a href="${pageContext.request.contextPath}/admin/questions" class="btn btn-secondary">Назад к списку</a>
</div>
</body>
</html>