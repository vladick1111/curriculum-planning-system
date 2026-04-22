<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Факультеты</title>
    <style>
        body { font-family: Arial, sans-serif; }
        table { border-collapse: collapse; width: 80%; margin: 20px auto; }
        th, td { border: 1px solid #ddd; padding: 8px; text-align: left; }
        th { background-color: #4CAF50; color: white; }
        .btn { display: inline-block; padding: 5px 10px; text-decoration: none; border-radius: 3px; }
        .btn-add { background-color: #4CAF50; color: white; padding: 10px 20px; margin: 20px auto; display: inline-block; }
        .btn-edit { background-color: #2196F3; color: white; }
        .btn-delete { background-color: #f44336; color: white; border: none; cursor: pointer; }
    </style>
</head>
<body>
    <h2 style="text-align:center">Список факультетов</h2>
    
    <div style="text-align:center">
        <a href="${pageContext.request.contextPath}/faculty/new" class="btn btn-add">+ Добавить факультет</a>
    </div>
    
    <table>
        <thead>
            <tr><th>ID</th><th>Полное название</th><th>Краткое название</th><th>Действия</th></tr>
        </thead>
        <tbody>
            <c:forEach var="faculty" items="${faculties}">
                <tr>
                    <td>${faculty.id}</td>
                    <td>${faculty.fullName}</td>
                    <td>${faculty.shortName}</td>
                    <td>
                        <a href="${pageContext.request.contextPath}/faculty/${faculty.id}" class="btn btn-edit">✏ Редактировать</a>
                        <form action="${pageContext.request.contextPath}/faculty/delete" method="post" style="display:inline">
                            <input type="hidden" name="id" value="${faculty.id}">
                            <button type="submit" class="btn btn-delete" onclick="return confirm('Удалить факультет?')">🗑 Удалить</button>
                        </form>
                    </td>
                </tr>
            </c:forEach>
        </tbody>
    </table>
    
    <div style="text-align:center; margin-top:20px">
        <a href="${pageContext.request.contextPath}/">← На главную</a>
    </div>
</body>
</html>