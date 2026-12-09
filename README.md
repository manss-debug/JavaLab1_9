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
