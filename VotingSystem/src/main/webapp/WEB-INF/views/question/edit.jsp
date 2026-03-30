<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="http://java.sun.com/jsp/jstl/core" prefix="c" %>
<html>
<head>
    <title>Редактирование вопроса</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>${question == null ? "Новый вопрос" : "Редактирование вопроса"}</h2>
    <form action="${pageContext.request.contextPath}/admin/questions/save" method="post">
        <c:if test="${question != null}">
            <input type="hidden" name="id" value="${question.id}">
        </c:if>
        <div class="form-group">
            <label>Голосование:</label>
            <select name="voteId" class="form-control" required>
                <c:forEach items="${votes}" var="v">
                    <option value="${v.id}" ${question != null && question.voteId == v.id ? 'selected' : ''}>
                        ${v.title}
                    </option>
                </c:forEach>
            </select>
        </div>
        <div class="form-group">
            <label>Содержание вопроса:</label>
            <textarea name="content" class="form-control" rows="3" required>${question.content}</textarea>
        </div>
        <div class="form-group">
            <label>Дата голосования (ГГГГ-ММ-ДД):</label>
            <input type="date" name="dateVote" class="form-control" value="${question.dateVote}" required>
        </div>
        <button type="submit" class="btn btn-success">Сохранить</button>
        <a href="${pageContext.request.contextPath}/admin/questions" class="btn btn-secondary">Отмена</a>
    </form>
</div>
</body>
</html>