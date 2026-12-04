package attributes;
// target - цель
// damage - урон

public class Attack {
    private int value;

    public Attack(int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Атака не можетт быть отрицательной");
        }
        this.value = value;
    }

    public Attack(Attack other) {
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
