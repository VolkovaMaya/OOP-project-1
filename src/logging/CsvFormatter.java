package logging;

public class CsvFormatter implements ILogFormatter {

    @Override
    public String format(LogEvent event) {
        if (event == null) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        sb.append(sanitizeCsv(event.getTimestamp().toString())).append(';')
                .append(sanitizeCsv(event.getLevel().name())).append(';')
                .append(sanitizeCsv(event.getSource())).append(';')
                .append(sanitizeCsv(event.getMessage()));
        return sb.toString();
    }

    private String sanitizeCsv(String value) {
        if (value == null) {
            return "";
        }
        StringBuilder cleaned = new StringBuilder(value.length());
        for (int i = 0; i < value.length(); i++) {
            char c = value.charAt(i);
            if (c == ';' || c == '\n' || c == '\r') {
                cleaned.append(' ');
            } else {
                cleaned.append(c);
            }
        }
        return cleaned.toString();
    }
}