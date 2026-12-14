package neutralobjects;

import logging.LogEvent;
import logging.LogLevel;
import units.Unit;

import java.util.Locale;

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

    @Override
    public void interact(Unit unit) {
        if (unit == null) {
            getLogger().log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Срабатывание ловушки #" + getId() + " отменено: юнит равен null"
            ));
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }

        if (triggered) {
            getLogger().log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Ловушка #" + getId() + " уже сработала"
            ));
            return;
        }

        unit.takeDamage(damage);
        triggered = true;

        getLogger().log(new LogEvent(
                LogLevel.INFO,
                getLogSource(),
                "Ловушка #" + getId() + " нанесла " + damage + " урона юниту #" + unit.getId() + " (" + unit.getType() + ")"
        ));
    }

    @Override
    public String toString() {
        return String.format(
                Locale.ROOT,
                "NeutralObject{type=Trap, id=%d, damage=%d, triggered=%b}",
                getId(),
                damage,
                triggered
        );
    }

    public void restoreState(boolean triggered) {
        this.triggered = triggered;
    }
}