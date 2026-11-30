package unitInfo;

import java.util.Map;
import java.util.HashMap;

public class UnitTypeInfo {
    private final int maxHealth;
    private final int baseAttack;
    private final double baseSpeed;
    private final int cost;
    private final UnitType type;

    private static final Map<UnitType, UnitTypeInfo> INFO_POOL = new HashMap<>();

    public UnitTypeInfo (int maxHealth, int baseAttack, double baseSpeed,int cost, UnitType type) {
        this.maxHealth = maxHealth;
        this.baseAttack = baseAttack;
        this.baseSpeed = baseSpeed;
        this.cost = cost;
        this.type = type;

    }

    public int getMaxHealth() {
        return maxHealth;
    }
    public int getBaseAttack() {
        return baseAttack;
    }
    public double getBaseSpeed() {
        return baseSpeed;
    }
    public int getCost() {
        return cost;
    }
    public UnitType getType() {
        return type;
    }

    static {
        INFO_POOL.put(UnitType.INFANTRY,
                new UnitTypeInfo(100, 15, 1.0, 50, UnitType.INFANTRY));

        INFO_POOL.put(UnitType.ARCHER,
                new UnitTypeInfo(70, 20, 1.2, 60, UnitType.ARCHER));

        INFO_POOL.put(UnitType.CAVALRY,
                new UnitTypeInfo(50, 30, 2, 90, UnitType.CAVALRY));

        INFO_POOL.put(UnitType.MAGE,
                new UnitTypeInfo(60, 25, 0.9, 70, UnitType.MAGE));
    }

    public static UnitTypeInfo getInfo(UnitType type) {
        return INFO_POOL.get(type);
    }
}
