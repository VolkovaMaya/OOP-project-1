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
            throw new IllegalArgumentException("Броня не может быть отрицательной");
        }
        this.value = value;
    }

    public int reduceDamage (int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Урон не может быть отрицательным");
        }
        return Math.max (0, damage - value);
    }

    public Armor(Armor other) {
        this.value = other.value;
    }

    public int getValue() {
        return value;
    }

    public void increase(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Число не может быть отрицательным");
        }
        value += amount;
    }
}
