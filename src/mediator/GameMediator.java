package mediator;
// turn - ход
import base.Base;
import field.GameField;
import terrain.TerrainMap;

import units.Unit;
import neutralobjects.NeutralObject;
import base.Building;

public class GameMediator {
    private static final int UNIT_PRODUCTION_COST = 30;
    private static final int BUILDING_COST = 50;
    private static final int HEAL_AMOUNT = 10;
    private static final int HEAL_SELF_COST = 5;

    private Base base;
    private GameField field;
    private TerrainMap terrainMap;

    private boolean attackUpgradeResearched = false;
    private int turnNumber = 1;
    private AttackCalculator attackCalculator = new AttackCalculator();

    public GameMediator(Base base, GameField field, TerrainMap terrainMap) {
        if (base == null || field == null || terrainMap == null) {
            throw new IllegalArgumentException( "Игровые объекты не могут быть равны нулю");
        }

        this.base = base;
        this.field = field;
        this.terrainMap = terrainMap;
    }

    public int getTurnNumber() {
        return turnNumber;
    }

    public void nextTurn() {
        turnNumber++;
        for (Unit unit : field) {
            unit.resetMovePoints();
        }
        System.out.println("Начался ход #" + turnNumber + ". Очки перемещения восстановлены.");
    }

    public Unit createUnit(String type, int x, int y) {
        Unit unit = base.createUnit(type, x, y);

        try {
            field.addUnit(x, y, unit);
        } catch (RuntimeException e) {
            base.removeUnit(unit.getId());
            throw e;
        }

        return unit;
    }

    public boolean moveUnit(int unitId, int x, int y) {
        Unit unit = findUnitById(unitId);
        if (unit == null) {
            return false;
        }
        return terrainMap.moveUnit(unit, x, y);
    }

    private Unit findUnitById(int unitId) {
        for (Unit unit : field) {
            if (unit.getId() == unitId) {
                return unit;
            }
        }
        return null;
    }

    public boolean attack(int attackerId, int targetId) {
        Unit attacker = findUnitById(attackerId);
        Unit target = findUnitById(targetId);

        if (attacker == null || target == null || attacker == target) {
            return false;
        }

        AttackCalculator.AttackCalculatorResult result = attackCalculator.applyDamage(attacker, target, terrainMap);

        if (result.isCritical()) {
            System.out.println("КРИТИЧЕСКИЙ УДАР");
        }

        System.out.println("Юнит " + attacker.getType() + " (ID=" + attacker.getId() +
                ") нанёс " + result.getFinalDamage() + " урона юниту " +
                target.getType() + " (ID=" + target.getId() + "). Осталось HP: " +
                target.getHealth().getValue());

        if (result.isTargetDestroyed()) {
            field.removeUnit(target.getX(), target.getY());
            System.out.println("Юнит " + target.getType() + " (ID=" + target.getId() + ") уничтожен :(");
        }

        return true;
    }

    public boolean collectResource(int unitId, int sourceId) {
        Unit unit = null;

        for (Unit current : field) {
            if (current.getId() == unitId) {
                unit = current;
                break;
            }
        }

        if (unit == null) {
            return false;
        }

        NeutralObject object = terrainMap.getNeutralObjectById(sourceId);

        if (object == null) {
            return false;
        }

        object.interact(unit);
        return true;
    }

    public boolean heal(int healerId, int targetId) {
        Unit healer = findUnitById(healerId);
        Unit target = findUnitById(targetId);

        if (healer == null || target == null || healer == target) {
            return false;
        }

        if (healer.getHealth().isZero() || target.getHealth().isZero()) {
            return false;
        }

        int selfCost = HEAL_SELF_COST;

        if (selfCost > 0 && healer.getHealth().getValue() <= selfCost) {
            return false;
        }

        if (selfCost > 0) {
            healer.takeDamage(selfCost);
        }

        target.getHealth().increase(HEAL_AMOUNT);

        return true;
    }

    public boolean buildBuilding(String type, int x, int y) {
        if (!type.equalsIgnoreCase("shelters")) {
            return false;
        }

        if (x < 0 || x >= terrainMap.getWidth() ||
                y < 0 || y >= terrainMap.getHeight()) {
            return false;
        }

        if (field.isOccupied(x, y, null)) {
            return false;
        }

        for (Building building : base.getBuildings()) {
            if (building.getX() == x && building.getY() == y) {
                return false;
            }
        }

        int cost = BUILDING_COST;

        if (!base.spendResources(cost)) {
            return false;
        }

        Building building = new Building(type, x, y, cost);
        base.addBuilding(building);
        return true;
    }

    public boolean research(String researchName) {
        if (!researchName.equals("attack_upgrade")) {
            return false;
        }

        if (attackUpgradeResearched) {
            return false;
        }

        for (Unit unit : field) {
            unit.getAttack().increase(5);
        }

        attackUpgradeResearched = true;
        return true;
    }

    public boolean distributeResources(String resourceType, String buildingType, int amount) {
        if (!resourceType.equalsIgnoreCase("wood")) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        Building targetBuilding = null;

        for (Building building : base.getBuildings()) {
            if (building.getName().equalsIgnoreCase(buildingType)) {
                targetBuilding = building;
                break;
            }
        }

        if (targetBuilding == null) {
            return false;
        }

        if (!base.spendResources(amount)) {
            return false;
        }

        targetBuilding.addResources(amount);
        return true;
    }

    public Unit produceUnit(String unitType, int buildingID) {
        Building targetBuilding = null;

        for (Building building : base.getBuildings()) {
            if (building.getId() == buildingID) {
                targetBuilding = building;
                break;
            }
        }

        if (targetBuilding == null) {
            return null;
        }

        if (!targetBuilding.getName().equalsIgnoreCase("shelters")) {
            return null;
        }

        int cost = UNIT_PRODUCTION_COST;

        if (targetBuilding.getResources() < cost) {
            return null;
        }

        int x = targetBuilding.getX() + 1;
        int y = targetBuilding.getY();

        if (!field.isInside(x, y) || field.isOccupied(x, y, null)) {
            return null;
        }

        Unit unit = createUnit(unitType, x, y);

        if (unit == null) {
            return null;
        }

        if (!targetBuilding.spendResources(cost)) {
            return null;
        }

        return unit;
    }


    public String getStats(String statsType) {
        if (statsType == null) {
            return "Юнитов: " + base.getUnitsCount()
                    + "\nЗданий: " + base.getBuildings().size()
                    + "\nРесурсов базы: " + base.getResource();
        }

        switch (statsType.toLowerCase()) {
            case "units":
                StringBuilder unitsStats = new StringBuilder("Юниты:\n");

                for (Unit unit : field) {
                    unitsStats.append("ID: ")
                            .append(unit.getId())
                            .append(", тип: ")
                            .append(unit.getType())
                            .append(", здоровье: ")
                            .append(unit.getHealth().getValue())
                            .append(", атака: ")
                            .append(unit.getAttack().getValue())
                            .append("\n");
                }

                return unitsStats.toString();

            case "buildings":
                StringBuilder buildingsStats = new StringBuilder("Здания:\n");

                for (Building building : base.getBuildings()) {
                    buildingsStats.append("ID: ")
                            .append(building.getId())
                            .append(", тип: ")
                            .append(building.getName())
                            .append(", координаты: ")
                            .append(building.getX())
                            .append(", ")
                            .append(building.getY())
                            .append(", ресурсы: ")
                            .append(building.getResources())
                            .append("\n");
                }

                return buildingsStats.toString();

            case "resources":
                return "Ресурсы базы: " + base.getResource();

            default:
                return "Неизвестный тип";
        }
    }

}