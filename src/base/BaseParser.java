package base;

import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BaseParser {

    private static final Pattern ENTRY_PATTERN = Pattern.compile("([a-zA-Z0-9_]+)=([^,}]+)");

    public Base parse(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Строка базы пуста");
        }

        String trimmed = line.trim();
        if (trimmed.startsWith("Base{") && trimmed.endsWith("}")) {
            trimmed = trimmed.substring("Base{".length(), trimmed.length() - "}".length());
        }

        Map<String, String> fields = new HashMap<>();
        Matcher matcher = ENTRY_PATTERN.matcher(trimmed);
        while (matcher.find()) {
            fields.put(matcher.group(1).trim(), matcher.group(2).trim());
        }

        int hp = parseIntField(fields, "hp");
        int maxUnits = parseIntField(fields, "maxUnits");
        int defenseLevel = parseIntField(fields, "defense");
        int resource = parseIntField(fields, "resource");

        return new Base(hp, maxUnits, defenseLevel, resource);
    }

    private int parseIntField(Map<String, String> fields, String key) {
        String raw = requireField(fields, key);
        try {
            return Integer.parseInt(raw);
        } catch (NumberFormatException e) {
            throw new IllegalArgumentException(
                    "Некорректное целое число для поля '" + key + "': " + raw, e
            );
        }
    }

    private String requireField(Map<String, String> fields, String key) {
        String value = fields.get(key);
        if (value == null || value.isEmpty()) {
            throw new IllegalArgumentException("Отсутствует обязательное поле: " + key);
        }
        return value;
    }
}