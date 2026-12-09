# Лабораторная работа 1.9 — Создание главной страницы проекта Java EE

## Описание
Учебное веб-приложение «Управление персоналом». Главная страница содержит шапку с логотипом, ссылки на разделы «Сотрудники» и «Должности», демонстрационную кнопку Bootstrap Popover и подвал. Шапка и подвал вынесены в отдельные JSP-файлы.

## Технологии
- Java 17
- Jakarta EE / JSP 3.0 API
- Apache Tomcat 10.0
- Maven (WAR)
- Bootstrap 5
- jQuery 3.6.4

## Запуск в IntelliJ IDEA
1. Открой папку проекта через **File → Open**.
2. Установи Project SDK = JDK 17 и дождись импорта Maven.
3. В PowerShell из корня проекта выполни `powershell -ExecutionPolicy Bypass -File .\scripts\download-libraries.ps1`, чтобы скачать локальные файлы Bootstrap 5 и jQuery.
4. Установи Apache Tomcat 10.0.
5. Открой **Run → Edit Configurations → Add New → Tomcat Server → Local**.
6. На вкладке **Deployment** добавь артефакт `persons:war exploded`.
7. Укажи Application context `/persons` и запусти Tomcat.
8. Открой `http://localhost:8080/persons/` (порт может отличаться в настройках Tomcat).

## Сборка WAR
```bash
mvn clean package
```
Готовый файл: `target/persons.war`.

## Ветки Git по методичке
Основная ветка — `master`, текущая разработка лабораторной 1.9 — `dev1`.
```bash
git init
git add .
git commit -m "Initial project"
git branch -M master
git checkout -b dev1
```
После проверки преподавателем изменения из `dev1` следует слить в `master`.

## Локальные библиотеки интерфейса
По методичке Bootstrap и jQuery подключаются локально. Для загрузки файлов выполни в PowerShell из корня проекта:
```powershell
powershell -ExecutionPolicy Bypass -File .\scripts\download-libraries.ps1
```
Скрипт скачает Bootstrap 5.3.3 (`bootstrap.min.css`, `bootstrap.bundle.min.js`) и jQuery 3.6.4 в папки `css` и `js` веб-приложения.

## Лабораторная работа 1.12 — Создание представлений веб-приложения

### Цель работы
Получить практические навыки создания представлений для проекта Java EE с использованием JSP и JSTL.

### Выполненные задачи
- Создана JSP-страница `role.jsp` для отображения должностей.
- Создана JSP-страница `person.jsp` для отображения сотрудников.
- Подключена библиотека JSTL.
- Использован Expression Language для вывода данных.
- Использован тег `c:forEach` для формирования таблиц.
- Созданы формы добавления должностей и сотрудников.
- Настроены переходы между страницами через сервлеты.
- Обновлена главная страница `index.jsp`.

### Структура представлений

```text
src/main/webapp/
├── views/
│   ├── role.jsp
│   └── person.jsp
└── index.jsp
```

### Маршруты

| Страница | Адрес |
|---|---|
| Главная | `/persons/` |
| Сотрудники | `/persons/person` |
| Должности | `/persons/role` |

### Используемые технологии
- Java 17
- JSP
- JSTL 3.0
- Jakarta Servlet API
- Apache Maven
- Apache Tomcat 10.1
- HTML и CSS

### Тестовые данные
Для проверки отображения созданы четыре должности и четыре сотрудника. Данные выводятся в таблицы с помощью JSTL.

### Сборка проекта

```bash
mvn clean package
```

Результат сборки: `target/persons.war`.

### Автор
GitHub: [manss-debug](https://github.com/manss-debug)