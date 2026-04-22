<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Учебные планы</title>
    <style>
        body { font-family: Arial, sans-serif; }
        table { border-collapse: collapse; width: 95%; margin: 20px auto; font-size: 14px; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        .btn-add { background-color: #4CAF50; color: white; padding: 10px 20px; text-decoration: none; display: inline-block; margin: 20px auto; border-radius: 5px; }
        .btn-edit { background-color: #2196F3; color: white; padding: 5px 10px; text-decoration: none; border-radius: 3px; }
        .btn-delete { background-color: #f44336; color: white; border: none; padding: 5px 10px; cursor: pointer; border-radius: 3px; }
        .header { text-align: center; }
        .nav-link { display: inline-block; margin-top: 20px; padding: 10px 20px; background-color: #3498db; color: white; text-decoration: none; border-radius: 5px; }
    </style>
</head>
<body>
    <h2 class="header">📖 Список учебных планов</h2>

    <div class="header">
        <c:if test="${sessionScope.user.role == 'ADMIN'}">
            <a href="${pageContext.request.contextPath}/curriculum/new" class="btn-add">+ Добавить учебный план</a>
        </c:if>
    </div>

    <table>
        <thead>
            <tr><th>ID</th><th>Учебный год</th><th>Направление</th><th>Квалификация</th><th>Форма</th><th>Название плана</th><th>Курс</th><th>Действия</th></tr>
        </thead>
        <tbody>
            <c:forEach var="curriculum" items="${curricula}">
                <tr>
                    <td>${curriculum.id}</td>
                    <td>${curriculum.academicYear}</td>
                    <td>${curriculum.speciality}</td>
                    <td>${curriculum.qualification}</td>
                    <td>${curriculum.formEducation}</td>
                    <td>${curriculum.nameCurriculum}</td>
                    <td>${curriculum.course}</td>
                    <td>
                        <c:if test="${sessionScope.user.role == 'ADMIN'}">
                            <a href="${pageContext.request.contextPath}/curriculum/${curriculum.id}" class="btn-edit">✏ Редактировать</a>
                            <form action="${pageContext.request.contextPath}/curriculum/delete" method="post" style="display:inline">
                                <input type="hidden" name="id" value="${curriculum.id}">
                                <button type="submit" class="btn-delete" onclick="return confirm('Удалить учебный план?')">🗑 Удалить</button>
                            </form>
                        </c:if>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>

    <div class="header">
        <a href="${pageContext.request.contextPath}/" class="nav-link">← На главную</a>
    </div>
</body>
</html>