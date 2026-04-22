<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Система управления учебными планами</title>
    <style>
        body { font-family: Arial, sans-serif; text-align: center; margin-top: 50px; background-color: #f0f0f0; }
        .container { width: 800px; margin: 0 auto; background-color: white; padding: 30px; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        h1 { color: #2c3e50; }
        .menu { margin-top: 30px; }
        .menu a { display: inline-block; margin: 10px; padding: 15px 25px; background-color: #3498db; color: white; text-decoration: none; border-radius: 5px; font-size: 18px; }
        .menu a:hover { background-color: #2980b9; }
        .user-info { margin-top: 20px; padding: 10px; background-color: #ecf0f1; border-radius: 5px; }
        .logout-btn { display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: #e74c3c; color: white; text-decoration: none; border-radius: 5px; }
        .logout-btn:hover { background-color: #c0392b; }
        .footer { margin-top: 30px; color: #7f8c8d; font-size: 12px; }
    </style>
</head>
<body>
    <div class="container">
        <h1>📚 Информационная система формирования учебных планов</h1>
        <p>Управление факультетами, кафедрами, учебными планами и дисциплинами</p>

        <div class="user-info">
            <p>👤 Вы вошли как: <strong>${sessionScope.user.username}</strong></p>
            <p>🎭 Роль: <strong>${sessionScope.user.role}</strong></p>
        </div>

        <div class="menu">
            <a href="${pageContext.request.contextPath}/faculty">🏢 Факультеты</a>
            <a href="${pageContext.request.contextPath}/chair">📚 Кафедры</a>
            <a href="${pageContext.request.contextPath}/curriculum">📖 Учебные планы</a>
            <a href="${pageContext.request.contextPath}/discipline">📝 Дисциплины</a>
        </div>

        <a href="${pageContext.request.contextPath}/logout" class="logout-btn">🚪 Выйти</a>

        <div class="footer">
            <p>Курсовой проект | Версия 1.0</p>
        </div>
    </div>
</body>
</html>