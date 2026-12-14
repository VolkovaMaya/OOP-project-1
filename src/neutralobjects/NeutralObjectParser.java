package neutralobjects;

import base.Base;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import strategies.IInteractionStrategy;

public class NeutralObjectParser {

    private static final Pattern ENTRY_PATTERN = Pattern.compile("([a-zA-Z0-9_]+)=([^,}]+)");

    private final Base defaultBase;
    private final Map<String, IInteractionStrategy> strategies = new HashMap<>();

    public NeutralObjectParser() {
        this(null);
    }

    public NeutralObjectParser(Base defaultBase) {
        this.defaultBase = defaultBase;
    }

    public void registerStrategy(String strategyName, IInteractionStrategy strategy) {
        if (strategyName != null && strategy != null) {
            strategies.put(strategyName, strategy);
        }
    }

    public NeutralObject parse(String line) {
        if (line == null || line.isBlank()) {
            throw new IllegalArgumentException("Строка нейтрального объекта пуста");
        }

        String trimmed = line.trim();
        if (trimmed.startsWith("NeutralObject{") && trimmed.endsWith("}")) {
            trimmed = trimmed.substring("NeutralObject{".length(), trimmed.length() - "}".length());
        }

        Map<String, String> fields = new HashMap<>();
        Matcher matcher = ENTRY_PATTERN.matcher(trimmed);
        while (matcher.find()) {
            fields.put(matcher.group(1).trim(), matcher.group(2).trim());
        }

        String type = requireField(fields, "type");

        return switch (type) {
            case "TreasureChest" -> {
                if (defaultBase == null) {
                    throw new IllegalStateException("Для создания TreasureChest нужна база (Base)");
                }
                int resources = parseIntField(fields, "resources");
                yield new TreasureChest(defaultBase, resources);
            }
            case "Trap" -> {
                int damage = parseIntField(fields, "damage");
                boolean triggered = parseBooleanField(fields, "triggered", false);
                Trap trap = new Trap(damage);
                trap.restoreState(triggered);
                yield trap;
            }
            case "EnergySource" -> {
                int healing = parseIntField(fields, "healing");
                boolean used = parseBooleanField(fields, "used", false);
                EnergySource source = new EnergySource(healing);
                source.restoreState(used);
                yield source;
            }
            case "Altar" -> {
                IInteractionStrategy inf = resolveStrategy(fields.get("infantry"));
                IInteractionStrategy arc = resolveStrategy(fields.get("archer"));
                IInteractionStrategy cav = resolveStrategy(fields.get("cavalry"));
                IInteractionStrategy mag = resolveStrategy(fields.get("mage"));
                yield new Altar(inf, arc, cav, mag);
            }
            default -> throw new IllegalArgumentException("Неизвестный тип нейтрального объекта: " + type);
        };
    }

    private IInteractionStrategy resolveStrategy(String name) {
        if (name == null || name.isBlank() || "none".equals(name)) {
            return null;
        }
        IInteractionStrategy strategy = strategies.get(name);
        if (strategy == null) {
            throw new IllegalArgumentException("Неизвестная стратегия: " + name);
        }
        return strategy;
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

    private boolean parseBooleanField(Map<String, String> fields, String key, boolean defaultValue) {
        String raw = fields.get(key);
        if (raw == null || raw.isBlank()) {
            return defaultValue;
        }
        String normalized = raw.trim().toLowerCase(java.util.Locale.ROOT);
        if ("true".equals(normalized)) {
            return true;
        }
        if ("false".equals(normalized)) {
            return false;
        }
        throw new IllegalArgumentException(
                "Некорректное логическое значение для поля '" + key + "': " + raw
        );
    }
}