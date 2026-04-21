# Яндекс.Диск API Tests

Проект автотестов для REST API Яндекс.Диска.

## Стек
- Java 17
- JUnit 5
- Maven
- Java HttpClient (стандартный)

## Покрытие тестами

| Метод  | Endpoint                    | Тест                              |
|--------|-----------------------------|-----------------------------------|
| GET    | /v1/disk                    | Информация о диске                |
| GET    | /v1/disk/resources          | Получить папку                    |
| GET    | /v1/disk/resources          | 404 для несуществующей папки      |
| GET    | /v1/disk                    | 401 без токена                    |
| PUT    | /v1/disk/resources          | Создать папку                     |
| PUT    | /v1/disk/resources          | 409 для существующей папки        |
| PUT    | /v1/disk/resources/publish  | Опубликовать ресурс               |
| POST   | /v1/disk/resources/copy     | Копировать папку                  |
| POST   | /v1/disk/resources/move     | Переместить папку                 |
| POST   | /v1/disk/resources/move     | 404 для несуществующей папки      |
| DELETE | /v1/disk/resources          | Удалить папку навсегда            |
| DELETE | /v1/disk/resources          | Удалить папку в корзину           |
| DELETE | /v1/disk/resources          | 404 для несуществующей папки      |

## Запуск

### 1. Получи OAuth токен
Зайди на https://yandex.ru/dev/disk/poligon/ и получи токен.

### 2. Установи переменную окружения
```bash
export YANDEX_TOKEN=твой_токен
```

### 3. Запусти тесты
```bash
mvn test
```

## Структура проекта
```
src/test/java/disk/
├── base/
│   └── BaseTest.java      — базовый класс с конфигурацией
├── utils/
│   └── DiskApi.java       — HTTP клиент для API
└── tests/
    ├── GetTests.java      — GET тесты
    ├── PutTests.java      — PUT тесты
    ├── PostTests.java     — POST тесты
    └── DeleteTests.java   — DELETE тесты
```