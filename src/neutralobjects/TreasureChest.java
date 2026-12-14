package neutralobjects;

//treasure chest - сундук с сокровищами
import base.Base;
import logging.LogEvent;
import logging.LogLevel;
import units.Unit;

import java.util.Locale;

public class TreasureChest extends NeutralObject {

    private Base base;
    private int resources;

    public TreasureChest(Base base, int resources) {
        super(null);

        if (base == null) {
            throw new IllegalArgumentException("База не может быть равна нулю");
        }

        if (resources < 0) {
            throw new IllegalArgumentException("Ресурсы не могут быть отрицательными");
        }

        this.base = base;
        this.resources = resources;
    }

    @Override
    public void interact(Unit unit) {
        if (unit == null) {
            getLogger().log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Сбор сундука #" + getId() + " отменён: юнит равен null"
            ));
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }

        base.addResources(resources);

        getLogger().log(new LogEvent(
                LogLevel.INFO,
                getLogSource(),
                "Сундук #" + getId() + " собран юнитом #" + unit.getId() + ", получено ресурсов: " + resources
        ));
    }

    @Override
    public String toString() {
        return String.format(
                Locale.ROOT,
                "NeutralObject{type=TreasureChest, id=%d, resources=%d}",
                getId(),
                resources
        );
    }
}