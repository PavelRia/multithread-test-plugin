# Multithread Test Plugin

Gradle плагин для автоматической настройки многопоточного выполнения тестов.

## Назначение

Плагин предоставляет предварительно настроенные параметры параллельного выполнения тестов, что позволяет:

- Сократить время выполнения тестов
- Автоматически адаптироваться к доступным ресурсам системы

## Как работает

Плагин настраивает два уровня параллелизма:

### Gradle уровень
- `maxParallelForks` = количество процессоров системы
- Запускает несколько JVM процессов одновременно

### JUnit 5 уровень
- Параллельное выполнение тестов внутри каждой JVM
- Динамическая стратегия создания потоков
- Concurrent режим по умолчанию

## Быстрый старт

### 1. Настройка репозиториев

В `settings.gradle` добавьте:

```gradle
pluginManagement {
    repositories {
        gradlePluginPortal()
        mavenCentral()
    }
}
```

### 2. Применение плагина

В `build.gradle` добавьте:

```gradle
plugins {
    id 'java'
    id 'org.springframework.boot' version '3.5.7'
    id 'ru.pavelriazanov.multithread-test' version '1.0.0'
}
```

## Настройки плагина

Плагин автоматически применяет следующие настройки к задаче `test`:

### Gradle конфигурация

| Параметр            | Значение                                        | Описание                             |
|---------------------|-------------------------------------------------|--------------------------------------|
| `maxParallelForks`  | `Runtime.runtime.availableProcessors()`         | Количество параллельных JVM процессов |

### JUnit 5 System Properties

| Свойство                                               | Значение       | Описание                           |
|--------------------------------------------------------|----------------|------------------------------------|
| `junit.jupiter.execution.parallel.enabled`             | `true`         | Включение параллельного выполнения |
| `junit.jupiter.execution.parallel.mode.default`        | `concurrent`   | Режим выполнения тестов            |
| `junit.jupiter.execution.parallel.config.strategy`     | `dynamic`      | Стратегия определения потоков      |

## Отключение для конкретных тестов

Если некоторые тесты используют общее состояние и не могут выполняться параллельно:

```java
import org.junit.jupiter.api.parallel.Execution;
import org.junit.jupiter.api.parallel.ExecutionMode;

@Execution(ExecutionMode.SAME_THREAD)
class DatabaseTest {
    // Этот класс будет выполняться последовательно
}
```
