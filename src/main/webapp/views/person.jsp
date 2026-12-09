
<%@ page language="java" contentType="text/html; charset=UTF-8"
         pageEncoding="UTF-8" %>
<%@ taglib prefix="c" uri="jakarta.tags.core" %>
<%@ page import="domain.Role" %>
<%@ page import="domain.Person" %>

<%
    Role r1 = new Role(1L, "Директор");
    Role r2 = new Role(2L, "Бухгалтер");
    Role r3 = new Role(3L, "Менеджер");
    Role r4 = new Role(4L, "Маркетолог");

    Role[] roles = new Role[]{r1, r2, r3, r4};
    pageContext.setAttribute("roles", roles);

    Person p1 = new Person(1L, "Иван", "Иванов",
            "+7 (961) 289-55-24", "ivanov@mail.ru", 1L, r1);

    Person p2 = new Person(2L, "Петр", "Петров",
            "+7 (961) 289-44-39", "petrov@mail.ru", 2L, r2);

    Person p3 = new Person(3L, "Сидор", "Сидоров",
            "+7 (961) 289-33-57", "sidorov@mail.ru", 3L, r3);

    Person p4 = new Person(4L, "Алексей", "Смирнов",
            "+7 (961) 289-22-15", "smirnov@mail.ru", 4L, r4);

    Person[] persons = new Person[]{p1, p2, p3, p4};
    pageContext.setAttribute("persons", persons);
%>

<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Сотрудники</title>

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

        .table-panel { flex: 3; }
        .form-panel { flex: 1; min-width: 230px; }

        table {
            width: 100%;
            border-collapse: collapse;
            font-size: 14px;
        }

        th, td {
            padding: 10px;
            border-bottom: 1px solid #ddd;
            text-align: left;
        }

        th { background: #edf3fa; }

        input, select {
            width: 95%;
            box-sizing: border-box;
            padding: 9px;
            margin: 7px 0 14px;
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
        <h2>Список сотрудников</h2>

        <table>
            <thead>
            <tr>
                <th>Код</th>
                <th>Фамилия</th>
                <th>Имя</th>
                <th>Должность</th>
                <th>Телефон</th>
                <th>Эл. почта</th>
                <th>Редактировать</th>
                <th>Удалить</th>
            </tr>
            </thead>

            <tbody>
            <c:forEach var="person" items="${persons}">
                <tr>
                    <td>${person.id}</td>
                    <td><c:out value="${person.lastName}"/></td>
                    <td><c:out value="${person.firstName}"/></td>
                    <td><c:out value="${person.role}"/></td>
                    <td><c:out value="${person.phone}"/></td>
                    <td><c:out value="${person.email}"/></td>
                    <td>✏️</td>
                    <td>🗑️</td>
                </tr>
            </c:forEach>
            </tbody>
        </table>
    </div>

    <div class="panel form-panel">
        <h2>Новый сотрудник</h2>

        <form method="post" action="">
            <label for="lastname">Фамилия</label>
            <input type="text" id="lastname" name="lastname">

            <label for="firstname">Имя</label>
            <input type="text" id="firstname" name="firstname">

            <label for="role">Должность</label>

            <select id="role" name="role">
                <option value="">Выберите должность</option>

                <c:forEach var="role" items="${roles}">
                    <option value="${role.id}">
                        <c:out value="${role.namerole}"/>
                    </option>
                </c:forEach>
            </select>

            <label for="phone">Телефон</label>
            <input type="text" id="phone" name="phone">

            <label for="email">Эл. почта</label>
            <input type="email" id="email" name="email">

            <button type="submit">Добавить</button>
        </form>
    </div>

</div>

</body>
</html>
