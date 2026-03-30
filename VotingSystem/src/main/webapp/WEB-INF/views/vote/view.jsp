<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Просмотр голосования</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Голосование: ${vote.title}</h2>
    <hr>
    <dl class="row">
        <dt class="col-sm-2">ID:</dt>
        <dd class="col-sm-10">${vote.id}</dd>

        <dt class="col-sm-2">Тема:</dt>
        <dd class="col-sm-10">${vote.title}</dd>

        <dt class="col-sm-2">Дата начала:</dt>
        <dd class="col-sm-10">${vote.dateStart}</dd>

        <dt class="col-sm-2">Дата окончания:</dt>
        <dd class="col-sm-10">${vote.dateFinish}</dd>

        <dt class="col-sm-2">Статус:</dt>
        <dd class="col-sm-10">${vote.status}</dd>
    </dl>
    
    <div>
        <a href="${pageContext.request.contextPath}/admin/votes/edit?id=${vote.id}" class="btn btn-warning">Редактировать</a>
        <form action="${pageContext.request.contextPath}/admin/votes/delete" method="post" style="display:inline">
            <input type="hidden" name="id" value="${vote.id}">
            <button type="submit" class="btn btn-danger" onclick="return confirm('Удалить голосование?')">Удалить</button>
        </form>
        <a href="${pageContext.request.contextPath}/admin/votes" class="btn btn-secondary">Назад к списку</a>
    </div>

    <hr>
    <h3>Вопросы голосования</h3>
    <c:if test="${empty questions}">
        <p>Нет вопросов для этого голосования.</p>
    </c:if>
    <c:if test="${not empty questions}">
        <table class="table table-striped">
            <thead>
                <tr><th>ID</th><th>Содержание вопроса</th><th>Дата голосования</th><th>Действия</th></tr>
            </thead>
            <tbody>
                <c:forEach items="${questions}" var="q">
                    <tr>
                        <td>${q.id}</td>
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
    </c:if>
    <a href="${pageContext.request.contextPath}/admin/questions/new?voteId=${vote.id}" class="btn btn-primary">Добавить вопрос</a>
</div>
</body>
</html>