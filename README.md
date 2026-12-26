# Как JUnit находит @Test — своя реализация

Учебная практика: своя аннотация `@TestId` и сканер, который по классу собирает план прогона.

## Структура

| Файл | Назначение |
|---|---|
| `src/manualtestannotation/TestId.java` | Аннотация с `@Retention(RUNTIME)` и `@Target(METHOD)` |
| `src/manualtestannotation/Checklist.java` | 5 методов: 4 аннотированы, 1 — нет |
| `src/manualtestannotation/EmptyChecklist.java` | Класс без аннотированных методов (проверка T4) |
| `src/manualtestannotation/TestStep.java` | Запись плана: `TestStep(id, methodName, order)` |
| `src/manualtestannotation/TestPlanScanner.java` | Сканер: `buildPlan(Class<?>)` |
| `src/manualtestannotation/Main.java` | Демонстрационный запуск |

## Как это работает

1. `getDeclaredMethods()` возвращает все методы класса.
2. `isAnnotationPresent(TestId.class)` отбирает только помеченные методы.
3. Для каждого создаётся `TestStep` с id, именем метода и order.
4. План сортируется по `order` и печатается.

Сканер не создаёт экземпляр класса и не вызывает методы — он только читает метаданные.

## Запуск

Windows (PowerShell):

```powershell
javac -encoding UTF-8 -d out src\manualtestannotation\*.java
java '-Dstdout.encoding=UTF-8' -cp out manualtestannotation.Main
```

Linux/macOS:

```bash
javac -encoding UTF-8 -d out src/manualtestannotation/*.java
java -Dstdout.encoding=UTF-8 -cp out manualtestannotation.Main
```

`-Dstdout.encoding=UTF-8` нужен, чтобы в консоли Windows корректно отобразились кириллица и стрелка `→`. В IntelliJ IDEA консоль обычно уже настроена на UTF-8.

## Ожидаемый вывод

```text
План прогона для Checklist:
  1. TC-101 → checkLogin
  2. TC-102 → checkTaskCreated
  3. TC-103 → checkCommentAdded
  4. TC-104 → checkLogout

Кейсов нет
```

## Почему RUNTIME

- `SOURCE` — аннотация отбрасывается компилятором и не попадает в байткод.
- `CLASS` — аннотация есть в `.class`, но reflection её не видит: `isAnnotationPresent()` всегда вернёт `false`.
- `RUNTIME` — единственный вариант, при котором сканер во время выполнения может прочитать аннотацию.

## Если открываете в IntelliJ IDEA

Если папка `src` не распознана как источник: правый клик по `src` → **Mark Directory as → Sources Root**. Затем запустите `Main`.
