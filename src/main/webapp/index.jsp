<%@ page language="java" contentType="text/html; charset=UTF-8" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html lang="ru">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1">
    <title>Управление персоналом</title>
    <link href="${pageContext.request.contextPath}/css/bootstrap.min.css" rel="stylesheet">
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
<div class="container-fluid px-0 page-shell">
    <jsp:include page="/views/header.jsp" />

    <main class="container py-5">
        <section class="intro text-center mb-5">
            <span class="eyebrow">КАДРОВАЯ ИНФОРМАЦИОННАЯ СИСТЕМА</span>
            <h1 class="mt-2">Функции системы</h1>
            <p class="text-secondary">Выберите раздел для работы с данными предприятия</p>
        </section>

        <div class="row g-4 justify-content-center">
            <div class="col-12 col-md-6 col-lg-5">
                <a class="function-card" href="#employees">
                    <div class="function-icon">👥</div>
                    <div><h2>Сотрудники</h2><p>Просмотр и управление сведениями о сотрудниках</p></div>
                    <span class="card-arrow">→</span>
                </a>
            </div>
            <div class="col-12 col-md-6 col-lg-5">
                <a class="function-card" href="#positions">
                    <div class="function-icon">💼</div>
                    <div><h2>Должности</h2><p>Просмотр списка должностей предприятия</p></div>
                    <span class="card-arrow">→</span>
                </a>
            </div>
        </div>

        <div class="text-center mt-5">
            <button type="button" class="btn btn-primary px-4" data-bs-toggle="popover"
                    data-bs-title="Сообщение" data-bs-content="Ура, Bootstrap 5 работает!">
                Проверить Bootstrap
            </button>
        </div>
        <div class="alert alert-info mt-4 text-center" role="alert">
            Демонстрационная главная страница. Разделы сотрудников и должностей будут реализованы в следующих лабораторных работах.
        </div>
    </main>

    <jsp:include page="/views/footer.jsp" />
</div>
<script src="${pageContext.request.contextPath}/js/jquery-3.6.4.min.js"></script>
<script src="${pageContext.request.contextPath}/js/bootstrap.bundle.min.js"></script>
<script>
    document.querySelectorAll('[data-bs-toggle="popover"]').forEach(function (element) {
        new bootstrap.Popover(element);
    });
</script>
</body>
</html>
