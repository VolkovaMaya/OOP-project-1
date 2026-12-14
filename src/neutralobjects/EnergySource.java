package neutralobjects;

//source - источник

import logging.LogEvent;
import logging.LogLevel;
import units.Unit;

import java.util.Locale;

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
            getLogger().log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Использование источника энергии #" + getId() + " отменено: юнит равен null"
            ));
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }

        if (used) {
            getLogger().log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Источник энергии #" + getId() + " уже использован"
            ));
            return;
        }

        if (unit.getHealth().isZero()) {
            getLogger().log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Источник энергии #" + getId() + " не применён: юнит #" + unit.getId() + " уничтожен"
            ));
            return;
        }

        int oldHealth = unit.getHealth().getValue();
        unit.getHealth().increase(healing);
        int restored = unit.getHealth().getValue() - oldHealth;
        used = true;

        getLogger().log(new LogEvent(
                LogLevel.INFO,
                getLogSource(),
                "Источник энергии #" + getId() + " восстановил " + restored + " HP юниту #" + unit.getId() + " (" + unit.getType() + ")"
        ));
    }

    @Override
    public String toString() {
        return String.format(
                Locale.ROOT,
                "NeutralObject{type=EnergySource, id=%d, healing=%d, used=%b}",
                getId(),
                healing,
                used
        );
    }

    public void restoreState(boolean used) {
        this.used = used;
    }
}