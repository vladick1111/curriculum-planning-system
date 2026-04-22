<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Форма кафедры</title>
    <style>
        body { font-family: Arial, sans-serif; }
        .form-container { width: 500px; margin: 50px auto; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; font-weight: bold; margin-bottom: 5px; }
        input[type="text"], select { width: 100%; padding: 8px; box-sizing: border-box; }
        button { padding: 10px 20px; background-color: #4CAF50; color: white; border: none; cursor: pointer; border-radius: 5px; }
        .cancel { background-color: #f44336; text-decoration: none; padding: 10px 20px; color: white; display: inline-block; margin-left: 10px; border-radius: 5px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2 style="text-align:center">
            <c:if test="${empty chair}">➕ Добавление кафедры</c:if>
            <c:if test="${not empty chair}">✏ Редактирование кафедры</c:if>
        </h2>

        <form action="${pageContext.request.contextPath}/chair/${empty chair ? '' : 'update'}" method="post">
            <c:if test="${not empty chair}">
                <input type="hidden" name="id" value="${chair.id}">
            </c:if>

            <div class="form-group">
                <label>Факультет:</label>
                <select name="facultyId" required>
                    <option value="">Выберите факультет</option>
                    <c:forEach var="faculty" items="${faculties}">
                        <option value="${faculty.id}" ${not empty chair and chair.faculty.id == faculty.id ? 'selected' : ''}>
                            ${faculty.fullName}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label>Код кафедры:</label>
                <input type="text" name="code" value="${chair.code}" required>
            </div>

            <div class="form-group">
                <label>Полное название:</label>
                <input type="text" name="fullName" value="${chair.fullName}" required>
            </div>

            <div class="form-group">
                <label>Краткое название:</label>
                <input type="text" name="shortName" value="${chair.shortName}" required>
            </div>

            <div style="text-align:center">
                <button type="submit">💾 Сохранить</button>
                <a href="${pageContext.request.contextPath}/chair" class="cancel">❌ Отмена</a>
            </div>
        </form>
    </div>
</body>
</html>