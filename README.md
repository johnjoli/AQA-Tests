# 🚀 AQA-Tests (Java Automation Framework)

[![Java](https://img.shields.io/badge/Java-17-blue.svg)](https://adoptium.net/)
[![Maven](https://img.shields.io/badge/Maven-3.8+-red.svg)](https://maven.apache.org/)
[![JUnit5](https://img.shields.io/badge/JUnit-5-green.svg)](https://junit.org/junit5/)
[![Selenide](https://img.shields.io/badge/Selenide-7.x-yellow.svg)](https://selenide.org/)
[![Allure Report](https://shields.io)](https://allurereport.org)
[![GitHub Actions](https://github.com/johnjoli/AQA-Tests/actions/workflows/ci.yml/badge.svg)](https://github.com/johnjoli/AQA-Tests/actions)

Комплексный фреймворк для автоматизации тестирования, покрывающий все уровни современного приложения: от UI и REST API до баз данных, асинхронных очередей (Kafka) и мокирования внешних сервисов.

![img.png](img.png)

## 🛠 Технологический стек

* **Язык и сборка:** Java 17, Maven
* **Тестовый фреймворк и отчётность:** JUnit 5 (включая параметризацию), Hamcrest, Allure Report
* **UI-автоматизация:** Selenide (Selenium WebDriver), Page Object Model
* **API-тестирование:** REST Assured, Jackson (POJO)
* **Базы данных:** PostgreSQL (JDBC)
* **Инфраструктура, очереди и моки:** Testcontainers (Docker), Apache Kafka, WireMock
* **CI/CD:** GitHub Actions (автозапуск на каждый `push` и `PR`)

## ✨ Ключевые особенности и покрытие

* **Полное тестовое покрытие:** UI-тесты, проверка REST API, валидация состояния БД, интеграция с брокерами сообщений и сквозные End-to-End (E2E) сценарии.
* **Архитектура API Clients:** Взаимодействие с API инкапсулировано в отдельные классы (`AuthApiClient`, `UserApiClient`), что изолирует тесты от изменений в контрактах.
* **Оптимизация UI-тестов:** Реализована быстрая авторизация через API с подстановкой Cookies, что ускоряет прогон UI-сценариев в 3 раза по сравнению с вводом данных через форму.
* **Асинхронное тестирование:** Проверка отправки и консьюминга сообщений в Apache Kafka с полной изоляцией окружения через Testcontainers.
* **Изоляция внешних зависимостей:** Использование WireMock для мокирования сторонних сервисов (включая симуляцию таймаутов и ответов `500 Internal Server Error`).
* **Автоматический CI/CD:** При каждом пуше GitHub Actions разворачивает окружение, поднимает PostgreSQL (через Services) и Kafka (через Testcontainers), прогоняет тесты и формирует отчёты.

## 📂 Структура проекта

```text
.github/workflows/       # Конфигурация CI/CD пайплайна
src/test/
├── java/
│   ├── api/             # API Clients (инкапсуляция запросов REST Assured)
│   ├── models/          # POJO-модели (Jackson) и утилиты БД (DbUtils)
│   ├── pages/           # Page Object классы (Selenide)
│   └── tests/           # Тестовые классы (UI, API, DB, Kafka, E2E)
└── resources/           # Конфигурационные файлы и simplelogger.properties
allure-results/          # Результаты выполнения тестов (генерируется при запуске)
```

## ⚙️ Требования для локального запуска

* **JDK 17** или новее
* **Apache Maven 3.6+** (рекомендуется 3.8+)
* **Docker** (должен быть запущен для работы Testcontainers)
* **Google Chrome** (или другой браузер, поддерживаемый Selenide)
* *Опционально:* локальные или удалённые инстансы PostgreSQL и Kafka, если тесты запускаются без Testcontainers.

## 🚀 Запуск тестов

Собрать проект и запустить весь набор тестов:
```bash
mvn clean test
```

Запустить отдельный тестовый класс (например, `LoginTest`):
```bash
mvn -Dtest=LoginTest test
```

Запустить тесты без предварительной очистки директории `target`:
```bash
mvn test
```

## 📊 Allure-отчёт

Сгенерировать и локально открыть интерактивный отчёт в браузере:
```bash
mvn allure:serve
```
> По умолчанию сырые результаты прогона сохраняются в директорию `allure-results/`.

## 🔧 Конфигурация

* **Зависимости и плагины:** настраиваются в корневом `pom.xml`.
* **Логирование:** параметры вывода логов задаются в `src/test/resources/simplelogger.properties`.
