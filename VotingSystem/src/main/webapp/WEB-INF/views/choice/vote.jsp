<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Голосование</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
     <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Голосование по вопросу</h2>
    <p><strong>Вопрос:</strong> ${question.content}</p>
    <form action="${pageContext.request.contextPath}/user/choices/save" method="post">
        <input type="hidden" name="questionId" value="${question.id}">
        <div class="form-group">
            <label>Ваш выбор:</label>
            <textarea name="choiceUser" class="form-control" rows="3" required></textarea>
        </div>
        <button type="submit" class="btn btn-success">Отправить голос</button>
        <a href="${pageContext.request.contextPath}/user/choices" class="btn btn-secondary">Отмена</a>
    </form>
</div>
</body>
</html>