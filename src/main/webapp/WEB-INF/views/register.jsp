<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Регистрация</title>
    <style>
        body { font-family: Arial, sans-serif; background-color: #f0f0f0; text-align: center; margin-top: 100px; }
        .register-container { width: 350px; margin: 0 auto; background-color: white; padding: 30px; border-radius: 10px; box-shadow: 0 0 10px rgba(0,0,0,0.1); }
        h2 { color: #2c3e50; }
        input { width: 100%; padding: 10px; margin: 10px 0; box-sizing: border-box; border: 1px solid #ddd; border-radius: 5px; }
        button { width: 100%; padding: 10px; background-color: #4CAF50; color: white; border: none; cursor: pointer; border-radius: 5px; font-size: 16px; }
        button:hover { background-color: #45a049; }
        .error { color: red; margin-bottom: 10px; }
        .login-link { margin-top: 20px; display: inline-block; color: #3498db; text-decoration: none; }
    </style>
</head>
<body>
    <div class="register-container">
        <h2>📝 Регистрация нового пользователя</h2>

        <c:if test="${not empty error}">
            <p class="error">❌ ${error}</p>
        </c:if>

        <form action="${pageContext.request.contextPath}/register" method="post">
            <input type="text" name="username" placeholder="Логин" required>
            <input type="password" name="password" placeholder="Пароль" required>
            <input type="password" name="confirmPassword" placeholder="Подтвердите пароль" required>
            <button type="submit">Зарегистрироваться</button>
        </form>

        <a href="${pageContext.request.contextPath}/login" class="login-link">← Уже есть аккаунт? Войдите</a>
    </div>
</body>
</html>