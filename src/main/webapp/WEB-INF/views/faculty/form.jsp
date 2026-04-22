<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Форма факультета</title>
    <style>
        body { font-family: Arial, sans-serif; }
        .form-container { width: 500px; margin: 50px auto; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; font-weight: bold; margin-bottom: 5px; }
        input[type="text"] { width: 100%; padding: 8px; box-sizing: border-box; }
        button { padding: 10px 20px; background-color: #4CAF50; color: white; border: none; cursor: pointer; border-radius: 5px; }
        .cancel { background-color: #f44336; text-decoration: none; padding: 10px 20px; color: white; display: inline-block; margin-left: 10px; border-radius: 5px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2 style="text-align:center">
            <c:if test="${empty faculty}">➕ Добавление факультета</c:if>
            <c:if test="${not empty faculty}">✏ Редактирование факультета</c:if>
        </h2>

        <form action="${pageContext.request.contextPath}/faculty/${empty faculty ? '' : 'update'}" method="post">
            <c:if test="${not empty faculty}">
                <input type="hidden" name="id" value="${faculty.id}">
            </c:if>

            <div class="form-group">
                <label>Полное название:</label>
                <input type="text" name="fullName" value="${faculty.fullName}" required>
            </div>

            <div class="form-group">
                <label>Краткое название:</label>
                <input type="text" name="shortName" value="${faculty.shortName}" required>
            </div>

            <div style="text-align:center">
                <button type="submit">💾 Сохранить</button>
                <a href="${pageContext.request.contextPath}/faculty" class="cancel">❌ Отмена</a>
            </div>
        </form>
    </div>
</body>
</html>