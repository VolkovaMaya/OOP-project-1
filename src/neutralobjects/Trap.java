package neutralobjects;

import units.Unit;

public class Trap extends NeutralObject {

    private int damage;
    private boolean triggered;

    public Trap(int damage) {
        super(null);

        if (damage < 0) {
            throw new IllegalArgumentException("Урон не может быть отрицательным");
        }

        this.damage = damage;
        this.triggered = false;
    }

    public void trigger(Unit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }

        if (triggered) {
            System.out.println("Ловушка уже сработала");
            return;
        }

        unit.takeDamage(damage);
        triggered = true;

        System.out.println("Ловушка нанесла урон: " + damage);
    }
}