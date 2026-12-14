package mediator;
// turn - ход
import base.Base;
import field.GameField;
import logging.LogEvent;
import logging.LogLevel;
import terrain.TerrainMap;
import units.Unit;
import neutralobjects.NeutralObject;
import base.Building;
import logging.ILogger;
import logging.NullLogger;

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

    private ILogger logger_ = new NullLogger();

    public GameMediator(Base base, GameField field, TerrainMap terrainMap) {
        if (base == null || field == null || terrainMap == null) {
            throw new IllegalArgumentException( "Игровые объекты не могут быть равны нулю");
        }

        this.base = base;
        this.field = field;
        this.terrainMap = terrainMap;
    }

    public void setLogger(ILogger logger_) {
        this.logger_ = (logger_ != null) ? logger_ : new NullLogger();
        if (base != null) {
            base.setLogger(this.logger_);
        }
        if (field != null) {
            for (Unit unit : field) {
                unit.setLogger(this.logger_);
            }
        }
        if (terrainMap != null) {
            for (int y = 0; y < terrainMap.getHeight(); y++) {
                for (int x = 0; x < terrainMap.getWidth(); x++) {
                    NeutralObject obj = terrainMap.getNeutralObjectAt(x, y);
                    if (obj != null) {
                        obj.setLogger(this.logger_);
                    }
                }
            }
        }
    }

    public int getTurnNumber() {
        return turnNumber;
    }

    public void nextTurn() {
        turnNumber++;
        for (Unit unit : field) {
            unit.resetMovePoints();
        }
        logger_.log(new LogEvent(LogLevel.INFO, "GAME",
                "Начался ход #" + turnNumber + ", очки перемещения юнитов восстановлены"));
    }

    public Unit createUnit(String type, int x, int y) {
        Unit unit;
        try {
            unit = base.createUnit(type, x, y);
        } catch (RuntimeException e) {
            throw e;
        }

        try {
            field.addUnit(x, y, unit);
        } catch (RuntimeException e) {
            base.removeUnit(unit.getId());
            logger_.log(new LogEvent(LogLevel.WARN, "UNIT",
                    "Не удалось разместить юнита #" + unit.getId() + " в (" + x + ", " + y + "): " + e.getMessage()));
            throw e;
        }

        unit.setLogger(this.logger_);
        logger_.log(new LogEvent(LogLevel.INFO, "UNIT",
                "Юнит #" + unit.getId() + " (" + unit.getType() + ") размещён на поле в (" + x + ", " + y + ")"));
        return unit;
    }

    public boolean moveUnit(int unitId, int x, int y) {
        Unit unit = findUnitById(unitId);
        if (unit == null) {
            logger_.log(new LogEvent(LogLevel.WARN, "UNIT",
                    "Перемещение отменено: юнит #" + unitId + " не найден на поле"));
            return false;
        }
        boolean moved = terrainMap.moveUnit(unit, x, y);
        if (!moved) {
            logger_.log(new LogEvent(LogLevel.WARN, "UNIT",
                    "Перемещение юнита #" + unitId + " в (" + x + ", " + y + ") не удалось"));
        }
        return moved;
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
            logger_.log(new LogEvent(LogLevel.WARN, "COMBAT",
                    "Атака отменена: некорректные цели (атакующий=#" + attackerId + ", цель=#" + targetId + ")"));
            return false;
        }

        AttackCalculator.AttackCalculatorResult result = attackCalculator.applyDamage(attacker, target, terrainMap);





        logger_.log(new LogEvent(LogLevel.INFO, "COMBAT",
                "Атака: #" + attacker.getId() + " -> #" + target.getId() +
                        ", урон=" + result.getFinalDamage() +
                        (result.isCritical() ? " (критический)" : "") +
                        ", осталось HP=" + target.getHealth().getValue()));

        if (result.isTargetDestroyed()) {
            field.removeUnit(target.getX(), target.getY());
            logger_.log(new LogEvent(LogLevel.INFO, "COMBAT",
                    "Юнит #" + target.getId() + " (" + target.getType() + ") уничтожен и удален с поля"));
        }

        return true;
    }

    public boolean collectResource(int unitId, int sourceId) {
        Unit unit = findUnitById(unitId);

        if (unit == null) {
            logger_.log(new LogEvent(LogLevel.WARN, "ENV",
                    "Сбор ресурса отменён: юнит #" + unitId + " не найден"));
            return false;
        }

        NeutralObject object = terrainMap.getNeutralObjectById(sourceId);

        if (object == null) {
            logger_.log(new LogEvent(LogLevel.WARN, "ENV",
                    "Сбор ресурса отменён: объект #" + sourceId + " не найден"));
            return false;
        }

        object.setLogger(this.logger_);
        object.interact(unit);

        return true;
    }

    public boolean heal(int healerId, int targetId) {
        Unit healer = findUnitById(healerId);
        Unit target = findUnitById(targetId);

        if (healer == null || target == null || healer == target) {
            logger_.log(new LogEvent(LogLevel.WARN, "UNIT",
                    "Лечение отменено: некорректные юниты (целитель=#" + healerId + ", цель=#" + targetId + ")"));
            return false;
        }

        if (healer.getHealth().isZero() || target.getHealth().isZero()) {
            logger_.log(new LogEvent(LogLevel.WARN, "UNIT",
                    "Лечение отменено: один из юнитов уничтожен"));
            return false;
        }

        int selfCost = HEAL_SELF_COST;

        if (selfCost > 0 && healer.getHealth().getValue() <= selfCost) {
            logger_.log(new LogEvent(LogLevel.WARN, "UNIT",
                    "Лечение отменено: у целителя #" + healerId + " недостаточно HP для лечения (" + selfCost + ")"));
            return false;
        }

        if (selfCost > 0) {
            healer.takeDamage(selfCost);
        }

        target.getHealth().increase(HEAL_AMOUNT);
        logger_.log(new LogEvent(LogLevel.INFO, "UNIT",
                "Юнит #" + healerId + " вылечил юнита #" + targetId + " на +" + HEAL_AMOUNT + " HP"));

        return true;
    }

    public boolean buildBuilding(String type, int x, int y) {
        if (type == null || !type.equalsIgnoreCase("shelters")) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Не удалось построить здание: неизвестный тип '" + type + "'"));
            return false;
        }

        if (x < 0 || x >= terrainMap.getWidth() ||
                y < 0 || y >= terrainMap.getHeight()) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Не удалось построить здание '" + type + "': координаты (" + x + ", " + y + ") вне поля"));
            return false;
        }

        if (field.isOccupied(x, y, null)) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Не удалось построить здание '" + type + "' в (" + x + ", " + y + "): клетка занята"));
            return false;
        }

        for (Building building : base.getBuildings()) {
            if (building.getX() == x && building.getY() == y) {
                logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                        "Не удалось построить здание '" + type + "' в (" + x + ", " + y + "): на клетке уже есть здание"));
                return false;
            }
        }

        int cost = BUILDING_COST;

        if (!base.spendResources(cost)) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Недостаточно ресурсов для постройки '" + type + "' в (" + x + ", " + y + "), нужно: " + cost));
            return false;
        }

        Building building = new Building(type, x, y, cost);
        base.addBuilding(building);
        logger_.log(new LogEvent(LogLevel.INFO, "BASE",
                "Построено здание '" + type + "' (id=" + building.getId() + ") в (" + x + ", " + y + "), стоимость=" + cost));
        return true;
    }

    public boolean research(String researchName) {
        if (researchName == null || !researchName.equals("attack_upgrade")) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Неизвестное исследование: '" + researchName + "'"));
            return false;
        }

        if (attackUpgradeResearched) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Исследование '" + researchName + "' уже было выполнено"));
            return false;
        }

        for (Unit unit : field) {
            unit.getAttack().increase(5);
        }

        attackUpgradeResearched = true;
        logger_.log(new LogEvent(LogLevel.INFO, "BASE",
                "Завершено исследование '" + researchName + "': атака юнитов увеличена на 5"));
        return true;
    }


    public boolean distributeResources(String resourceType, String buildingType, int amount) {
        if (resourceType == null || !resourceType.equalsIgnoreCase("wood")) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Распределение отменено: неподдерживаемый тип ресурса '" + resourceType + "'"));
            return false;
        }

        if (amount <= 0) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Распределение отменено: некорректное количество ресурса " + amount));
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
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Распределение отменено: здание типа '" + buildingType + "' не найдено"));
            return false;
        }

        if (!base.spendResources(amount)) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Распределение отменено: недостаточно ресурсов на базе (нужно " + amount + ")"));
            return false;
        }

        targetBuilding.addResources(amount);
        logger_.log(new LogEvent(LogLevel.INFO, "BASE",
                "Передано " + amount + " ед. '" + resourceType + "' в здание #" + targetBuilding.getId() +
                        " (" + targetBuilding.getName() + ")"));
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
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Производство юнита отменено: здание #" + buildingID + " не найдено"));
            return null;
        }

        if (!targetBuilding.getName().equalsIgnoreCase("shelters")) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Производство юнита отменено: здание #" + buildingID + " не является убежищем"));
            return null;
        }

        int cost = UNIT_PRODUCTION_COST;

        if (targetBuilding.getResources() < cost) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Производство юнита отменено: на здании #" + buildingID + " недостаточно ресурсов (нужно " + cost +
                            ", есть " + targetBuilding.getResources() + ")"));
            return null;
        }

        int x = targetBuilding.getX() + 1;
        int y = targetBuilding.getY();

        if (!field.isInside(x, y) || field.isOccupied(x, y, null)) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Производство юнита отменено: клетка (" + x + ", " + y + ") недоступна или занята"));
            return null;
        }

        if (!targetBuilding.spendResources(cost)) {
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Производство юнита отменено: не удалось списать " + cost +
                            " ресурсов со здания #" + buildingID));
            return null;
        }

        Unit unit;
        try {
            unit = createUnit(unitType, x, y);
        } catch (RuntimeException e) {
            targetBuilding.addResources(cost);
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Производство юнита '" + unitType + "' на здании #" + buildingID +
                            " не удалось, ресурсы возвращены (" + cost + "): " + e.getMessage()));
            throw e;
        }

        if (unit == null) {
            targetBuilding.addResources(cost);
            logger_.log(new LogEvent(LogLevel.WARN, "BASE",
                    "Производство юнита '" + unitType + "' на здании #" + buildingID +
                            " не удалось, ресурсы возвращены (" + cost + ")"));
            return null;
        }

        logger_.log(new LogEvent(LogLevel.INFO, "BASE",
                "Произведён юнит #" + unit.getId() + " (" + unitType + ") на здании #" + buildingID +
                        " в (" + x + ", " + y + ")"));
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