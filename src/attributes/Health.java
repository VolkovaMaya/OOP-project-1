package attributes;
/*
decrease - снижаться
increase - увеличивать
amount - количество
 */

public class Health {
    private int value;

    public Health (int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Health cannot be negative");
        }
        this.value = value;
    }
    public void decrease (int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        value = Math.max(0, value - amount);
    }

    public void increase (int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Amount cannot be negative");
        }
        value += amount;
    }

    public boolean isZero() {
        return (value == 0);
    }

    public int getValue() {
        return value;
    }
}
