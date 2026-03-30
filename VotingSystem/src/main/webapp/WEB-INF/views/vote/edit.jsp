<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Редактирование голосования</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>${vote == null ? "Новое голосование" : "Редактирование голосования"}</h2>
    <form action="${pageContext.request.contextPath}/admin/votes/save" method="post">
        <c:if test="${vote != null}">
            <input type="hidden" name="id" value="${vote.id}">
        </c:if>
        <div class="form-group">
            <label>Тема:</label>
            <input type="text" name="title" class="form-control" value="${vote.title}" required>
        </div>
        <div class="form-group">
            <label>Дата начала (ГГГГ-ММ-ДД):</label>
            <input type="date" name="dateStart" class="form-control" value="${vote.dateStart}" required>
        </div>
        <div class="form-group">
            <label>Дата окончания:</label>
            <input type="date" name="dateFinish" class="form-control" value="${vote.dateFinish}" required>
        </div>
        <div class="form-group">
            <label>Статус:</label>
            <select name="status" class="form-control">
                <option value="PLANNED" ${vote.status == 'PLANNED' ? 'selected' : ''}>Планируется</option>
                <option value="ACTIVE" ${vote.status == 'ACTIVE' ? 'selected' : ''}>Активно</option>
                <option value="CLOSED" ${vote.status == 'CLOSED' ? 'selected' : ''}>Закрыто</option>
            </select>
        </div>
        <button type="submit" class="btn btn-success">Сохранить</button>
        <a href="${pageContext.request.contextPath}/admin/votes" class="btn btn-secondary">Отмена</a>
    </form>
</div>
</body>
</html>