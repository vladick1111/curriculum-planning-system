<%@ page contentType="text/html;charset=UTF-8" language="java" %>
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
    </style>
</head>
<body>
    <div class="container">
        <h1>Информационная система формирования учебных планов</h1>
        <p>Управление факультетами, кафедрами, учебными планами и дисциплинами</p>
        
        <div class="menu">
            <a href="${pageContext.request.contextPath}/faculty">Факультеты</a>
            <a href="#">Кафедры</a>
            <a href="#">Учебные планы</a>
            <a href="#">Дисциплины</a>
        </div>
        
        <p style="margin-top: 40px; color: #7f8c8d;">Курсовой проект | Версия 1.0</p>
    </div>
</body>
</html>