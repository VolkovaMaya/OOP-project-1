package base;

import logging.LogEvent;
import logging.LogLevel;
import units.Unit;
import factories.UnitFactory;

import java.io.PrintStream;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Locale;
import java.util.Map;
import observer.IObserver;
import observer.UnitEvent;
import logging.ILogger;
import logging.NullLogger;
// defense - защита
// spend - тратить
public class Base implements IObserver {
    private int health;
    private int maxUnits;
    private int defenseLevel;
    private int resource;
    private ArrayList<Unit> units;
    private Map<String, UnitFactory> factories;
    private ArrayList<Building> buildings = new ArrayList<>();
    private ILogger logger_ = new NullLogger();

    public Base (int health, int maxUnits, int defenseLevel, int resource) {
        this.health = health;
        this.maxUnits = maxUnits;
        this.defenseLevel = defenseLevel;
        this.resource = resource;

        this.units = new ArrayList<>();
        this.factories = new HashMap<>();
    }

    public void setLogger(ILogger logger_) {
        this.logger_ = (logger_ != null) ? logger_ : new NullLogger();
    }

    protected ILogger getLogger() {
        return logger_;
    }

    protected String getLogSource() {
        return "BASE";
    }

    public void addFactory(String type, UnitFactory factory) {
        factories.put(type, factory);
    }

    public Unit createUnit(String type, int x, int y) {
        if (units.size() >= maxUnits) {
            logger_.log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    String.format(Locale.ROOT, "Не удалось создать юнита '%s' в (%d, %d): достигнут лимит (%d)", type, x, y, maxUnits)
            ));
            throw new IllegalStateException("Достигнут лимит юнитов");
        }

        UnitFactory factory = factories.get(type);

        if (factory == null) {
            logger_.log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    String.format(Locale.ROOT, "Не удалось создать юнита в (%d, %d): неизвестный тип '%s'", x, y, type)
            ));
            throw new IllegalArgumentException("Неизвестный тип юнита: " + type);
        }

        Unit unit = factory.createUnit(x, y);
        units.add(unit);
        unit.subscribe(this);
        unit.notifyCreated();

        logger_.log(new LogEvent(
                LogLevel.INFO,
                getLogSource(),
                String.format(Locale.ROOT, "Создан юнит %s (id=%d) в (%d, %d); всего юнитов: %d/%d",
                        type, unit.getId(), x, y, units.size(), maxUnits)
        ));
        return unit;
    }

    public boolean removeUnit(int unitId) {
        for (int i = 0; i < units.size(); i++) {
            Unit unit = units.get(i);

            if (unit.getId() == unitId) {
                unit.unsubscribe(this);
                units.remove(i);
                return true;
            }
        }
        return false;
    }

    public int getUnitsCount() {
        return units.size();
    }

    public int getResource() {
        return resource;
    }

    @Override
    public void onUnitEvent(UnitEvent event) {

        if (event.getType().equals("Убит")) {
            removeUnit(event.getUnitId());
        }
    }

    public void addResources(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Число не может быть отрицательным");
        }

        resource += amount;
    }

    public void addBuilding(Building building) {
        if (building == null) {
            throw new IllegalArgumentException("Здание не может быть равным нулю");
        }

        buildings.add(building);
    }

    public ArrayList<Building> getBuildings() {
        return new ArrayList<>(buildings);
    }

    public boolean spendResources(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Количество ресурсов не может быть отрицательным");
        }

        if (resource < amount) {
            return false;
        }

        resource -= amount;
        return true;
    }

    @Override
    public String toString() {
        return String.format(
                Locale.ROOT,
                "Base{hp=%d, maxUnits=%d, defense=%d, resource=%d, unitsCount=%d, buildingsCount=%d}",
                health,
                maxUnits,
                defenseLevel,
                resource,
                units.size(),
                buildings.size()
        );
    }

    public void printTo(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Поток вывода не может быть равен нулю");
        }
        out.println(this.toString());
    }

    public void logState(ILogger targetLogger, LogLevel level) {
        ILogger activeLogger = (targetLogger != null) ? targetLogger : this.logger_;
        LogLevel effectiveLevel = (level != null) ? level : LogLevel.INFO;
        if (activeLogger != null) {
            activeLogger.log(new LogEvent(effectiveLevel, getLogSource(), this.toString()));
        }
    }
}




