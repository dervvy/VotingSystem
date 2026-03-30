<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Результаты голосования: ${votingUser.lastName} ${votingUser.firstName}</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
        <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Результаты голосования пользователя</h2>
    <p><strong>Пользователь:</strong> ${votingUser.lastName} ${votingUser.firstName} (${votingUser.email})</p>
    <c:choose>
        <c:when test="${empty choices}">
            <div class="alert alert-info">Пользователь ещё не участвовал в голосовании.</div>
        </c:when>
        <c:otherwise>
            <table class="table table-striped">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Вопрос</th>
                        <th>Ответ</th>
                    </tr>
                </thead>
                <tbody>
                <c:forEach items="${choices}" var="ch" varStatus="status">
                    <tr>
                        <td>${status.count}</td>
                        <td>${questionContents[ch.questionId]}</td>
                        <td>${ch.choiceUser}</td>
                    </tr>
                </c:forEach>
                </tbody>
            </table>
        </c:otherwise>
    </c:choose>
    <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-secondary">Назад к списку пользователей</a>
</div>
</body>
</html>