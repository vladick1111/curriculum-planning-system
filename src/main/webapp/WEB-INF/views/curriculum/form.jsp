<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Форма учебного плана</title>
    <style>
        body { font-family: Arial, sans-serif; }
        .form-container { width: 600px; margin: 50px auto; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; font-weight: bold; margin-bottom: 5px; }
        input[type="text"], input[type="number"], select { width: 100%; padding: 8px; box-sizing: border-box; }
        button { padding: 10px 20px; background-color: #4CAF50; color: white; border: none; cursor: pointer; border-radius: 5px; }
        .cancel { background-color: #f44336; text-decoration: none; padding: 10px 20px; color: white; display: inline-block; margin-left: 10px; border-radius: 5px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2 style="text-align:center">
            <c:if test="${empty curriculum}">➕ Добавление учебного плана</c:if>
            <c:if test="${not empty curriculum}">✏ Редактирование учебного плана</c:if>
        </h2>

        <form action="${pageContext.request.contextPath}/curriculum/${empty curriculum ? '' : 'update'}" method="post">
            <c:if test="${not empty curriculum}">
                <input type="hidden" name="id" value="${curriculum.id}">
            </c:if>

            <div class="form-group">
                <label>Учебный год:</label>
                <input type="text" name="academicYear" value="${curriculum.academicYear}" placeholder="2024-2025" required>
            </div>

            <div class="form-group">
                <label>Направление подготовки:</label>
                <input type="text" name="speciality" value="${curriculum.speciality}" required>
            </div>

            <div class="form-group">
                <label>Квалификация:</label>
                <select name="qualification" required>
                    <option value="">Выберите</option>
                    <option value="Бакалавр" ${curriculum.qualification == 'Бакалавр' ? 'selected' : ''}>Бакалавр</option>
                    <option value="Магистр" ${curriculum.qualification == 'Магистр' ? 'selected' : ''}>Магистр</option>
                    <option value="Специалист" ${curriculum.qualification == 'Специалист' ? 'selected' : ''}>Специалист</option>
                </select>
            </div>

            <div class="form-group">
                <label>Форма обучения:</label>
                <select name="formEducation" required>
                    <option value="">Выберите</option>
                    <option value="Очная" ${curriculum.formEducation == 'Очная' ? 'selected' : ''}>Очная</option>
                    <option value="Заочная" ${curriculum.formEducation == 'Заочная' ? 'selected' : ''}>Заочная</option>
                    <option value="Очно-заочная" ${curriculum.formEducation == 'Очно-заочная' ? 'selected' : ''}>Очно-заочная</option>
                </select>
            </div>

            <div class="form-group">
                <label>Название плана:</label>
                <input type="text" name="nameCurriculum" value="${curriculum.nameCurriculum}" required>
            </div>

            <div class="form-group">
                <label>Курс:</label>
                <input type="number" name="course" value="${curriculum.course}" min="1" max="6" required>
            </div>

            <div style="text-align:center">
                <button type="submit">💾 Сохранить</button>
                <a href="${pageContext.request.contextPath}/curriculum" class="cancel">❌ Отмена</a>
            </div>
        </form>
    </div>
</body>
</html>