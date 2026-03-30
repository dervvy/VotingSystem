<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<html>
<head>
    <title>Редактирование пользователя</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <h2>${votingUser.id == null ? "Новый пользователь" : "Редактирование пользователя"}</h2>
    <form action="${pageContext.request.contextPath}/admin/users/save" method="post">
        <c:if test="${votingUser.id != null}">
            <input type="hidden" name="id" value="${votingUser.id}">
        </c:if>
        <div class="form-group">
            <label>Фамилия:</label>
            <input type="text" name="lastName" class="form-control" value="${votingUser.lastName}" required>
        </div>
        <div class="form-group">
            <label>Имя:</label>
            <input type="text" name="firstName" class="form-control" value="${votingUser.firstName}" required>
        </div>
        <div class="form-group">
            <label>Email (будет использоваться как логин):</label>
            <c:choose>
                <c:when test="${votingUser.id == null}">
                    <input type="email" name="email" class="form-control" value="${votingUser.email}" required>
                </c:when>
                <c:otherwise>
                    <input type="email" name="email" class="form-control" value="${votingUser.email}" readonly>
                </c:otherwise>
            </c:choose>
        </div>
        <div class="form-group">
            <label>Телефон:</label>
            <input type="text" name="phone" class="form-control" value="${votingUser.phone}">
        </div>
        <div class="form-group">
            <label>Статус:</label>
            <select name="status" class="form-control">
                <option value="NOT_VOTED" ${votingUser.status == 'NOT_VOTED' ? 'selected' : ''}>Не голосовал</option>
                <option value="VOTED" ${votingUser.status == 'VOTED' ? 'selected' : ''}>Проголосовал</option>
            </select>
        </div>

        <!-- Блок для учётной записи -->
        <hr>
        <h4>Учётная запись для входа</h4>
        <c:if test="${votingUser.id == null}">
            <div class="form-group">
                <label>Пароль:</label>
                <input type="password" name="password" class="form-control" required>
            </div>
        </c:if>
        <c:if test="${votingUser.id != null}">
            <div class="form-group">
                <label>Новый пароль (оставьте пустым, если не менять):</label>
                <input type="password" name="password" class="form-control">
            </div>
        </c:if>

        <button type="submit" class="btn btn-success">Сохранить</button>
        <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-secondary">Отмена</a>
    </form>
</div>
</body>
</html>