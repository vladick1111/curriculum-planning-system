<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib uri="jakarta.tags.core" prefix="c" %>
<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Форма дисциплины</title>
    <style>
        body { font-family: Arial, sans-serif; }
        .form-container { width: 650px; margin: 50px auto; padding: 20px; border: 1px solid #ddd; border-radius: 5px; }
        .form-group { margin-bottom: 15px; }
        label { display: block; font-weight: bold; margin-bottom: 5px; }
        input[type="text"], input[type="number"], select { width: 100%; padding: 8px; box-sizing: border-box; }
        .row { display: flex; gap: 15px; }
        .row .form-group { flex: 1; }
        .radio-group { display: flex; gap: 30px; align-items: center; margin-top: 5px; }
        .radio-group div { display: flex; align-items: center; gap: 5px; }
        .radio-group input[type="radio"] { width: auto; margin: 0; }
        button { padding: 10px 20px; background-color: #4CAF50; color: white; border: none; cursor: pointer; border-radius: 5px; }
        .cancel { background-color: #f44336; text-decoration: none; padding: 10px 20px; color: white; display: inline-block; margin-left: 10px; border-radius: 5px; }
    </style>
</head>
<body>
    <div class="form-container">
        <h2 style="text-align:center">
            <c:if test="${empty discipline}">➕ Добавление дисциплины</c:if>
            <c:if test="${not empty discipline}">✏ Редактирование дисциплины</c:if>
        </h2>

        <form action="${pageContext.request.contextPath}/discipline/${empty discipline ? '' : 'update'}" method="post">
            <c:if test="${not empty discipline}">
                <input type="hidden" name="id" value="${discipline.id}">
            </c:if>

            <div class="form-group">
                <label>Учебный план:</label>
                <select name="curriculumId" required>
                    <option value="">Выберите учебный план</option>
                    <c:forEach var="curriculum" items="${curricula}">
                        <option value="${curriculum.id}" ${not empty discipline and discipline.curriculum.id == curriculum.id ? 'selected' : ''}>
                            ${curriculum.nameCurriculum}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label>Кафедра:</label>
                <select name="chairId" required>
                    <option value="">Выберите кафедру</option>
                    <c:forEach var="chair" items="${chairs}">
                        <option value="${chair.id}" ${not empty discipline and discipline.chair.id == chair.id ? 'selected' : ''}>
                            ${chair.fullName}
                        </option>
                    </c:forEach>
                </select>
            </div>

            <div class="form-group">
                <label>Наименование:</label>
                <input type="text" name="nameDiscipline" value="${discipline.nameDiscipline}" required>
            </div>

            <div class="row">
                <div class="form-group">
                    <label>Курс:</label>
                    <input type="number" name="course" value="${discipline.course}" min="1" max="6" required>
                </div>
                <div class="form-group">
                    <label>Семестр:</label>
                    <input type="number" name="semester" value="${discipline.semester}" min="1" max="12" required>
                </div>
            </div>

            <div class="row">
                <div class="form-group">
                    <label>Лекции:</label>
                    <input type="number" name="lecture" value="${discipline.lecture}" min="0">
                </div>
                <div class="form-group">
                    <label>Лабораторные:</label>
                    <input type="number" name="laboratory" value="${discipline.laboratory}" min="0">
                </div>
                <div class="form-group">
                    <label>Практические:</label>
                    <input type="number" name="practical" value="${discipline.practical}" min="0">
                </div>
            </div>

            <div class="form-group">
                <label>Форма контроля:</label>
                <div class="radio-group">
                    <div>
                        <input type="radio" name="examType" value="exam" id="examRadio" ${not empty discipline and discipline.examen == true ? 'checked' : ''}>
                        <label>📝 Экзамен</label>
                    </div>
                    <div>
                        <input type="radio" name="examType" value="setoff" id="setoffRadio" ${not empty discipline and discipline.setOff == true ? 'checked' : ''}>
                        <label>✅ Зачет</label>
                    </div>
                    <div>
                        <input type="radio" name="examType" value="none" id="noneRadio" ${empty discipline or (discipline.examen == false and discipline.setOff == false) ? 'checked' : ''}>
                        <label>⭕ Нет</label>
                    </div>
                </div>
            </div>

            <input type="hidden" name="examen" id="examenHidden" value="${not empty discipline and discipline.examen == true ? 'true' : 'false'}">
            <input type="hidden" name="setOff" id="setOffHidden" value="${not empty discipline and discipline.setOff == true ? 'true' : 'false'}">

            <div style="text-align:center; margin-top:20px;">
                <button type="submit">💾 Сохранить</button>
                <a href="${pageContext.request.contextPath}/discipline" class="cancel">❌ Отмена</a>
            </div>
        </form>
    </div>

    <script>
        const examRadio = document.getElementById('examRadio');
        const setoffRadio = document.getElementById('setoffRadio');
        const noneRadio = document.getElementById('noneRadio');
        const examenHidden = document.getElementById('examenHidden');
        const setOffHidden = document.getElementById('setOffHidden');

        function updateHiddenFields() {
            if (examRadio.checked) {
                examenHidden.value = 'true';
                setOffHidden.value = 'false';
            } else if (setoffRadio.checked) {
                examenHidden.value = 'false';
                setOffHidden.value = 'true';
            } else {
                examenHidden.value = 'false';
                setOffHidden.value = 'false';
            }
        }

        examRadio.addEventListener('change', updateHiddenFields);
        setoffRadio.addEventListener('change', updateHiddenFields);
        noneRadio.addEventListener('change', updateHiddenFields);
    </script>
</body>
</html>