<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>${vote.title}</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Голосование: ${vote.title}</h2>
    <c:if test="${empty questions}">
        <p>В этом голосовании нет вопросов.</p>
    </c:if>
    <c:if test="${not empty questions}">
        <table class="table table-striped">
            <thead>
                <tr><th>ID</th><th>Вопрос</th><th>Действие</th>
            </thead>
            <tbody>
            <c:forEach items="${questions}" var="q">
                <tr>
                    <td>${q.id}</td>
                    <td>${q.content}</td>
                    <td>
                        <c:choose>
                            <c:when test="${votedMap[q.id]}">
                                <span class="text-success">Вы уже проголосовали</span>
                            </c:when>
                            <c:otherwise>
                                <a href="${pageContext.request.contextPath}/user/choices/vote?questionId=${q.id}" class="btn btn-primary btn-sm">Проголосовать</a>
                            </c:otherwise>
                        </c:choose>
                    </td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </c:if>
    <a href="${pageContext.request.contextPath}/user/choices" class="btn btn-secondary">К списку голосований</a>
</div>
</body>
</html>