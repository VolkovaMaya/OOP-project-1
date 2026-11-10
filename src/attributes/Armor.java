package attributes;
/*
Armor - броня
reduce - уменьшаться
damage - урон
 */

public class Armor {
    private int value;

    public Armor (int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Armor cannot be negative");
        }
        this.value = value;
    }

    public int reduceDamage (int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Damage cannot be negative");
        }
        return Math.max (0, damage - value);
    }

    public int getValue() {
        return value;
    }
}
