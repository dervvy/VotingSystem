<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Система голосования</title>
    <link href="https://cdn.jsdelivr.net/npm/bootstrap@5.3.0-alpha1/dist/css/bootstrap.min.css" rel="stylesheet">
    <link href="${pageContext.request.contextPath}/css/style.css" rel="stylesheet">
    <link href="https://fonts.googleapis.com/css2?family=Inter:wght@400;500;600;700&display=swap" rel="stylesheet">
</head>
<body>
<div class="container">
    <!-- Hero-секция -->
    <div class="jumbotron">
        <div class="d-flex justify-content-between align-items-center flex-wrap">
            <div>
                <h1 class="display-4">Информационная подсистема<br>ведения голосования</h1>
                <p class="lead">Управляйте голосованиями, вопросами и результатами</p>
            </div>
            <div class="mt-3 mt-md-0">
                <c:if test="${not empty sessionScope.user}">
                    <div class="badge-user">
                        <i>👤</i> ${sessionScope.user.username} (${sessionScope.user.role})
                        <a href="${pageContext.request.contextPath}/logout" class="btn btn-sm btn-outline-light ms-2">Выйти</a>
                    </div>
                </c:if>
            </div>
        </div>
    </div>

    <!-- Карточки -->
    <div class="row g-4">
        <!-- Администраторские карточки -->
        <c:if test="${sessionScope.user.role == 'ADMIN'}">
            <div class="col-md-6 col-lg-3">
                <div class="card h-100">
                    <div class="card-body">
                        <div class="card-title">📋 Управление голосованиями</div>
                        <div class="card-text">Создание, редактирование и удаление голосований</div>
                        <a href="${pageContext.request.contextPath}/admin/votes" class="btn btn-primary mt-auto">Перейти →</a>
                    </div>
                </div>
            </div>
            <div class="col-md-6 col-lg-3">
                <div class="card h-100">
                    <div class="card-body">
                        <div class="card-title">❓ Управление вопросами</div>
                        <div class="card-text">Добавление вопросов к голосованиям</div>
                        <a href="${pageContext.request.contextPath}/admin/questions" class="btn btn-primary mt-auto">Перейти →</a>
                    </div>
                </div>
            </div>
            <div class="col-md-6 col-lg-3">
                <div class="card h-100">
                    <div class="card-body">
                        <div class="card-title">👥 Управление пользователями</div>
                        <div class="card-text">Создание голосующих и учётных записей</div>
                        <a href="${pageContext.request.contextPath}/admin/users" class="btn btn-primary mt-auto">Перейти →</a>
                    </div>
                </div>
            </div>
        </c:if>

        <!-- Карточка голосования (доступна всем) -->
        <div class="col-md-6 col-lg-3">
            <div class="card h-100">
                <div class="card-body">
                    <div class="card-title">🗳️ Голосование</div>
                    <div class="card-text">Участвуйте в активных голосованиях</div>
                    <a href="${pageContext.request.contextPath}/user/choices" class="btn btn-primary mt-auto">Перейти →</a>
                </div>
            </div>
        </div>
    </div>

    <!-- Футер -->
    <div class="footer">
        <p>© 2025 Система ведения голосования. Все права защищены.</p>
    </div>
</div>
</body>
</html>