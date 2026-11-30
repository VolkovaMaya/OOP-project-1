package attributes;
/*
decrease - снижаться
increase - увеличивать
amount - количество
 */

public class Health {
    private int value;
    private final int maxValue;

    public Health (int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Здоровье не может быть отрицательным");
        }
        this.value = value;
        this.maxValue = value;
    }
    public void decrease (int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным");
        }
        value = Math.max(0, value - amount);
    }

    public void increase (int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Количество не может быть отрицательным");
        }
        value = Math.min(maxValue, value + amount);
    }

    public Health(Health other) {
        this.value = other.value;
        this.maxValue = other.maxValue;
    }

    public boolean isZero() {
        return value == 0;
    }

    public int getValue() {
        return value;
    }

    public int getMaxValue() {
        return maxValue;
    }
}
