package attributes;
// target - цель?
//damage - урон

public class Attack  {
    private int value;

    public Attack (int value) {
        if (value < 0) {
            throw new IllegalArgumentException("Attack  cannot be negative");
        }
        this.value = value;
    }

    /*
    в задании написано "возможно метод calculateDamage(targetArmor)", я пока вообще хз, что должен этот метод делать,
        если будет нужно, перепишу
    public int calculateDamage(int targetArmor) {
        return value;
    }
    */

    public int getValue() {
        return value;
    }
}

