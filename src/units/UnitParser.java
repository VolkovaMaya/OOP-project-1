package units;
// trimmed - подрезаннный (в данном контексте обрезанная строка)
// require field - обязательное/требуемое поле
import attributes.Armor;
import attributes.Attack;
import attributes.Health;
import java.util.HashMap;
import java.util.Map;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class UnitParser {

    @FunctionalInterface              //у интерфейса 1 метод
    public interface UnitCreator {
        Unit create(Health hp, Armor armor, Attack attack, int x, int y);
    }

    private static final Pattern ENTRY_PATTERN = Pattern.compile("([a-zA-Z0-9_]+)=([^,}]+)");
    private final Map<String, UnitCreator> creators_ = new HashMap<>();

    public UnitParser() {
        registerDefaults();
    }

    private void registerDefaults() {
        creators_.put("LightArcher", LightArcher::new);
        creators_.put("HeavyArcher", HeavyArcher::new);
        creators_.put("HorseArcher", HorseArcher::new);
        creators_.put("Cataphract", Cataphract::new);
        creators_.put("Spearman", Spearman::new);
        creators_.put("Swordsman", Swordsman::new);
        creators_.put("LightMage", LightMage::new);
        creators_.put("DarkMage", DarkMage::new);
    }

    public Unit parse(String line) {
        if (line == null || line.isBlank()) {                             //blank - пустой
            throw new IllegalArgumentException("Строка юнита пуста");
        }

        String trimmed = line.trim();
        if (trimmed.startsWith("Unit{") && trimmed.endsWith("}")) {
            trimmed = trimmed.substring("Unit{".length(), trimmed.length() - "}".length());
        }

        Map<String, String> fields = new HashMap<>();
        Matcher matcher = ENTRY_PATTERN.matcher(trimmed);
        while (matcher.find()) {
            fields.put(matcher.group(1).trim(), matcher.group(2).trim());
        }

        String type = requireField(fields, "type");
        int x = parseIntField(fields, "x");
        int y = parseIntField(fields, "y");
        int hp = parseIntField(fields, "hp");
        int armorVal = parseIntField(fields, "armor");
        int attackVal = parseIntField(fields, "attack");

        double currentMp = 0.0;
        double maxMp = 0.0;
        String mpRaw = fields.get("mp");
        boolean hasMp = false;
        if (mpRaw != null && mpRaw.contains("/")) {
            String[] parts = mpRaw.split("/", 2);
            currentMp = Double.parseDouble(parts[0].trim().replace(',', '.'));
            maxMp = Double.parseDouble(parts[1].trim().replace(',', '.'));
            hasMp = true;
        }

        UnitCreator creator = creators_.get(type);
        if (creator == null) {
            throw new IllegalArgumentException("Неизвестный тип юнита: " + type);
        }

        Unit unit = creator.create(
                new Health(hp),
                new Armor(armorVal),
                new Attack(attackVal),
                x,
                y
        );

        if (hasMp) {
            unit.maxMovePoints = maxMp;
            unit.currentMovePoints = currentMp;
        }

        return unit;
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