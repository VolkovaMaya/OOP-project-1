package base;

import units.Unit;
import factories.UnitFactory;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map;
import observer.IObserver;
import observer.UnitEvent;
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

    public Base (int health, int maxUnits, int defenseLevel, int resource) {
        this.health = health;
        this.maxUnits = maxUnits;
        this.defenseLevel = defenseLevel;
        this.resource = resource;

        this.units = new ArrayList<>();
        this.factories = new HashMap<>();
    }

    public void addFactory(String type, UnitFactory factory) {
        factories.put(type, factory);
    }

    public Unit createUnit (String type, int x, int y) {
        if (units.size() >= maxUnits) {
            throw new IllegalStateException("Достигнут лимит юнитов");
        }

        UnitFactory factory = factories.get(type);

        if (factory == null) {
            throw new IllegalArgumentException("Неизвестный тип юнита: " + type);
        }

        Unit unit = factory.createUnit(x, y);
        units.add(unit);
        unit.subscribe(this);
        unit.notifyCreated();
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
        System.out.println(
                "Событие: " + event.getType() +
                        ", ID юнита: " + event.getUnitId() +
                        ", урон: " + event.getDamage()
        );
        if (event.getType().equals("Destroyed")) {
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
}




