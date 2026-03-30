<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Просмотр пользователя</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Пользователь: ${votingUser.lastName} ${votingUser.firstName}</h2>
    <dl class="row">
        <dt class="col-sm-2">ID:</dt>
        <dd class="col-sm-10">${votingUser.id}</dd>

        <dt class="col-sm-2">Фамилия:</dt>
        <dd class="col-sm-10">${votingUser.lastName}</dd>

        <dt class="col-sm-2">Имя:</dt>
        <dd class="col-sm-10">${votingUser.firstName}</dd>

        <dt class="col-sm-2">Email:</dt>
        <dd class="col-sm-10">${votingUser.email}</dd>

        <dt class="col-sm-2">Телефон:</dt>
        <dd class="col-sm-10">${votingUser.phone}</dd>

        <dt class="col-sm-2">Статус:</dt>
        <dd class="col-sm-10">${votingUser.status}</dd>
    </dl>
    <a href="${pageContext.request.contextPath}/admin/users/edit?id=${votingUser.id}" class="btn btn-warning">Редактировать</a>
    <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-secondary">Назад к списку</a>
</div>
</body>
</html>