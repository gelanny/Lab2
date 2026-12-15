package by.edu.example.taskmanager.service;

import by.edu.example.taskmanager.exception.InvalidTaskPriorityException;
import by.edu.example.taskmanager.model.TaskPriority;
import org.springframework.stereotype.Component;

import java.util.Locale;

/**
 * Разбирает текстовое значение приоритета, полученное из внешнего запроса.
 *
 * <p>Некорректное значение не подменяется приоритетом по умолчанию: вместо этого
 * выбрасывается {@link InvalidTaskPriorityException}, сохраняющее исходную
 * {@link IllegalArgumentException} в качестве причины (cause).
 */
@Component
public class TaskPriorityParser {

    /**
     * Преобразует строку в приоритет без учёта регистра и окружающих пробелов.
     *
     * @param rawValue текстовое значение параметра; может быть {@code null}
     * @return приоритет или {@code null}, если параметр не передан
     * @throws InvalidTaskPriorityException если значение не соответствует {@link TaskPriority}
     */
    public TaskPriority parse(String rawValue) {
        if (rawValue == null) {
            return null;
        }
        try {
            return TaskPriority.valueOf(rawValue.trim().toUpperCase(Locale.ROOT));
        } catch (IllegalArgumentException ex) {
            throw new InvalidTaskPriorityException(rawValue, ex);
        }
    }
}
