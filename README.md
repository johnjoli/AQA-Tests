# AQA-Tests

Набор автоматизированных тестов для проверки API, UI и интеграционных компонентов приложений. Проект построен на Java и Maven с использованием JUnit 5, Selenide, REST Assured и Allure Report.

## Технологии

- Java 17
- Maven
- JUnit 5
- Selenide / Selenium
- REST Assured
- Jackson
- Hamcrest
- PostgreSQL JDBC
- WireMock
- Apache Kafka
- Testcontainers
- Allure Report

## Покрытие

- UI-тесты веб-приложения
- API-тесты и проверка ответов сервисов
- Авторизация через API
- Тестирование баз данных PostgreSQL
- Интеграция с Kafka
- Мокирование внешних API через WireMock
- Проверки сценариев end-to-end

## Структура проекта

```text
src/test/java/
├── api/        # Клиенты для работы с API
├── models/     # Модели данных и утилиты БД
├── pages/      # Page Object классы для UI-тестов
└── tests/      # JUnit-тесты

src/test/resources/  # Конфигурационные файлы тестов
allure-results/      # Результаты выполнения тестов Allure
```

## Требования

- JDK 17 или новее
- Apache Maven 3.6+
- Chrome или другой браузер, поддерживаемый Selenide
- Docker для тестов с Testcontainers
- PostgreSQL и Kafka, если используются соответствующие интеграционные тесты

## Запуск тестов

Собрать проект и запустить тесты:

```bash
mvn clean test
```

Запустить отдельный тестовый класс:

```bash
mvn -Dtest=LoginTest test
```

Запустить все тесты в директории `tests`:

```bash
mvn test
```

## Allure-отчёт

Сгенерировать и открыть Allure Report:

```bash
mvn allure:serve
```

По умолчанию результаты тестов сохраняются в `allure-results/`.

## Конфигурация

Основные параметры сборки и версии зависимостей находятся в `pom.xml`. Настройки логирования расположены в `src/test/resources/simplelogger.properties`.

## Примечание

Перед запуском интеграционных тестов убедитесь, что доступны необходимые внешние сервисы или Docker для создания контейнеров Testcontainers.
