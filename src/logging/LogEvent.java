package logging;

import java.time.Instant;
import java.time.format.DateTimeFormatter;

public class LogEvent {
    private final Instant timestamp;
    private final LogLevel level;
    private final String source;
    private final String message;

    public LogEvent(LogLevel level, String source, String message) {
        this(Instant.now(), level, source, message);
    }

    public LogEvent(Instant timestamp, LogLevel level, String source, String message) {
        this.timestamp = (timestamp != null) ? timestamp : Instant.now();
        if (level == null) {
            throw new NullPointerException("Уровень логирования не может быть равен нулю");
        }
        else this.level = level;
        this.source = (source != null && !source.isBlank()) ? source : "UNKNOWN";
        this.message = (message != null) ? message : "";
    }

    public static String getCurrentTimestamp() {
        return DateTimeFormatter.ISO_INSTANT.format(Instant.now());
    }

    public Instant getTimestamp() {
        return timestamp;
    }

    public LogLevel getLevel() {
        return level;
    }

    public String getSource() {
        return source;
    }

    public String getMessage() {
        return message;
    }
}