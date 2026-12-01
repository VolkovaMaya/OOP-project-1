package neutralobjects;

//source - источник

import units.Unit;

public class EnergySource extends NeutralObject {

    private int healing;
    private boolean used;

    public EnergySource(int healing) {
        super(null);

        if (healing < 0) {
            throw new IllegalArgumentException("Исцеление не может быть отрицательным");
        }

        this.healing = healing;
        this.used = false;
    }

    @Override
    public void interact(Unit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }

        if (used) {
            System.out.println("Источник энергии уже использован");
            return;
        }

        if (unit.getHealth().isZero()) {
            System.out.println("Нельзя восстановить здоровье удаленного юнита");
            return;
        }

        int oldHealth = unit.getHealth().getValue();

        unit.getHealth().increase(healing);

        int restored = unit.getHealth().getValue() - oldHealth;

        used = true;

        System.out.println("Восстановлено здоровья: " + restored);
    }
}