# Изменения относительно 01-student-starter

Исправлены дефекты стартовой версии (конфигурации checkstyle.xml, ruleset.xml, pom.xml не менялись, правила не отключались).

## TaskPriorityParser.java
- добавлен Javadoc класса и метода (Checkstyle MissingJavadocType);
- `toUpperCase()` -> `toUpperCase(Locale.ROOT)` (PMD UseLocaleWithCaseConversions);
- удалён пустой `catch` и подмена некорректного значения на `NORMAL` (PMD EmptyCatchBlock):
  теперь `throw new InvalidTaskPriorityException(rawValue, ex)` с сохранением cause.

## TaskService.java
- `title == ""` -> `title == null || title.isBlank()` (PMD UseEqualsToCompareStrings, SpotBugs ES_COMPARING_STRINGS_WITH_EQ, устранён NPE);
- `System.out.println` -> `log.debug("Creating task: titleLength={}", ...)` (PMD SystemPrintln).

Остальные файлы (исключения, ApiExceptionHandler, RequestCorrelationFilter, logback-spring.xml, quality.yml, тесты) без изменений.

Проверка: `mvn -B -ntp -Pquality-gate clean verify` (JDK 21, Maven 3.8.9+).
