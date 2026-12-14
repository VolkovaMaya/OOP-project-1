package logging;

import java.util.Locale;

public class LogFormatterFactory {

    public static ILogFormatter createFormatter(String type) {
        if (type == null) {
            throw new IllegalArgumentException("Тип форматировщика не может быть равен нулю");
        }
        return switch (type.trim().toLowerCase(Locale.ROOT)) {
            case "text" -> new TextFormatter();
            case "json" -> new JsonFormatter();
            case "csv" -> new CsvFormatter();
            default -> throw new IllegalArgumentException("Неизвестный тип форматировщика: " + type);
        };
    }
}