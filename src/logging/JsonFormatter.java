package logging;

public class JsonFormatter implements ILogFormatter {
    @Override
    public String format(LogEvent event) {
        if (event == null) {
            return "{}";
        }
        StringBuilder sb = new StringBuilder();
        sb.append("{\"timestamp\": \"")
                .append(escapeJson(event.getTimestamp().toString()))
                .append("\", \"level\": \"")
                .append(escapeJson(event.getLevel().name()))
                .append("\", \"source\": \"")
                .append(escapeJson(event.getSource()))
                .append("\", \"message\": \"")
                .append(escapeJson(event.getMessage()))
                .append("\"}");
        return sb.toString();
    }

    private String escapeJson(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder escaped = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            switch (c) {
                case '\\' -> escaped.append("\\\\");
                case '"' -> escaped.append("\\\"");
                case '\n' -> escaped.append("\\n");
                case '\r' -> escaped.append("\\r");
                case '\t' -> escaped.append("\\t");
                default -> escaped.append(c);
            }
        }
        return escaped.toString();
    }
}