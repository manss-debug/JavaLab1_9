
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="domain.Role" %>

<%
    Role r1 = new Role(1L, "Директор");
    Role r2 = new Role(2L, "Бухгалтер");
    Role r3 = new Role(3L, "Менеджер");
    Role r4 = new Role(4L, "Маркетолог");

    Role[] roles = new Role[]{r1, r2, r3, r4};
    pageContext.setAttribute("roles", roles);
%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Должности</title>

    <style>
        body {
            margin: 0;
            font-family: Arial, sans-serif;
            background: #f3f5f8;
            color: #333;
        }

        header {
            background: #1672e8;
            color: white;
            padding: 22px 35px;
            font-size: 24px;
        }

        .container {
            display: flex;
            gap: 20px;
            padding: 30px;
        }

        .panel {
            background: white;
            padding: 22px;
            border-radius: 8px;
            box-shadow: 0 2px 8px #00000012;
        }

        .table-panel { flex: 2; }
        .form-panel { flex: 1; }

        table {
            width: 100%;
            border-collapse: collapse;
        }

        th, td {
            padding: 12px;
            border-bottom: 1px solid #ddd;
            text-align: left;
        }

        th { background: #edf3fa; }

        input {
            width: 90%;
            padding: 10px;
            margin: 8px 0 18px;
            border: 1px solid #ccc;
            border-radius: 5px;
        }

        button {
            background: #1672e8;
            color: white;
            border: 0;
            padding: 11px 20px;
            border-radius: 5px;
            cursor: pointer;
        }

        a {
            color: white;
            margin-right: 20px;
        }
    </style>
</head>

<body>

<header>
    Управление персоналом
    <nav>
        <a href="${pageContext.request.contextPath}/person">Сотрудники</a>
        <a href="${pageContext.request.contextPath}/role">Должности</a>
    </nav>
</header>

<div class="container">

    <div class="panel table-panel">
        <h2>Список должностей</h2>

        <table>
            <thead>
            <tr>
                <th>Код</th>
                <th>Должность</th>
                <th>Редактировать</th>
                <th>Удалить</th>
            </tr>
            </thead>

            <tbody>
            <c:forEach var="role" items="${roles}">
                <tr>
                    <td>${role.id}</td>
                    <td><c:out value="${role.namerole}"/></td>
                    <td>✏️</td>
                    <td>🗑️</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>

    <div class="panel form-panel">
        <h2>Новая должность</h2>

        <form method="post" action="">
            <label for="inputRole">Должность</label>

            <input type="text"
                   id="inputRole"
                   name="inputRole"
                   placeholder="Введите должность">

            <button type="submit">Добавить</button>
        </form>
    </div>

</div>

</body>
</html>
