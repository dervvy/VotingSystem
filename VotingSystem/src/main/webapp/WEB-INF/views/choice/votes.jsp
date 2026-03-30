<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Активные голосования</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>Активные голосования</h2>
    <c:if test="${empty activeVotes}">
        <p>В данный момент нет активных голосований.</p>
    </c:if>
    <c:if test="${not empty activeVotes}">
        <div class="list-group">
            <c:forEach items="${activeVotes}" var="v">
                <a href="${pageContext.request.contextPath}/user/choices?voteId=${v.id}" class="list-group-item list-group-item-action">
                    <h5>${v.title}</h5>
                    <small>Дата начала: ${v.dateStart} | Дата окончания: ${v.dateFinish}</small>
                </a>
            </c:forEach>
        </div>
    </c:if>
    <a href="${pageContext.request.contextPath}/" class="btn btn-secondary mt-3">На главную</a>
</div>
</body>
</html>