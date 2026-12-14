package terrain;
// row - ряд
// total - общий, весь
import java.util.ArrayList;
import java.util.List;

import logging.*;
import neutralobjects.NeutralObject;
import units.Unit;
import field.GameField;

public class TerrainMap {
    private int width;
    private int height;
    private GameField field;

    private List<List<Terrain>> map;
    private List<List<NeutralObject>> neutralObjects;
    private ILogger logger_ = new NullLogger();

    public TerrainMap(int width, int height, GameField field) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Неверный размер");
        }
        if (field == null) {
            throw new IllegalArgumentException("Поле не может быть пустым");
        }

        this.width = width;
        this.height = height;
        this.field = field;
        map = new ArrayList<>();
        neutralObjects = new ArrayList<>();

        for (int y = 0; y < height; y++) {
            List<Terrain> row = new ArrayList<>();
            List<NeutralObject> objectRow = new ArrayList<>();

            for (int x = 0; x < width; x++) {
                row.add(new Plains());
                objectRow.add(null);
            }

            map.add(row);
            neutralObjects.add(objectRow);
        }
    }

    private boolean isInside(int x, int y) {
        return x >= 0 && x < width &&
                y >= 0 && y < height;
    }

    public void setLogger(ILogger logger_) {
        this.logger_ = (logger_ != null) ? logger_ : new NullLogger();
    }

    public Terrain getTerrain(int x, int y) {
        if (!isInside(x, y)) {
            throw new IndexOutOfBoundsException("Неверные координаты");
        }

        TerrainProxy proxy = new TerrainProxy(map.get(y).get(x));
        proxy.setLogger(this.logger_);
        return proxy;
    }

    public void setTerrain(int x, int y, Terrain terrain) {
        if (!isInside(x, y)) {
            logger_.log(new LogEvent(LogLevel.WARN, "ENV",
                    "Смена ландшафта отменена: неверные координаты (" + x + ", " + y + ")"));
            throw new IndexOutOfBoundsException("Неверные координаты");
        }

        if (terrain == null) {
            logger_.log(new LogEvent(LogLevel.WARN, "ENV",
                    "Смена ландшафта в (" + x + ", " + y + ") отменена: ландшафт равен null"));
            throw new IllegalArgumentException("Ландшафт не может быть равен нулю");
        }

        Terrain oldTerrain = map.get(y).get(x);
        map.get(y).set(x, terrain);

        String oldName = (oldTerrain != null) ? oldTerrain.getClass().getSimpleName() : "none";
        String newName = terrain.getClass().getSimpleName();

        logger_.log(new LogEvent(LogLevel.INFO, "ENV",
                "Ландшафт в (" + x + ", " + y + ") изменён: " + oldName + " -> " + newName));
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public void setNeutralObjectAt(int x, int y, NeutralObject object) {
        if (!isInside(x, y)) {
            throw new IndexOutOfBoundsException("Неверные координаты");
        }
        if (object == null) {
            throw new IllegalArgumentException("Объект не может быть равен нулю");
        }
        neutralObjects.get(y).set(x, object);
    }

    public NeutralObject getNeutralObjectAt(int x, int y) {
        if (!isInside(x, y)) {
            throw new IndexOutOfBoundsException("Неверные координаты");
        }
        return neutralObjects.get(y).get(x);
    }

    public boolean moveUnit(Unit unit, int x, int y) {
        if (unit == null || field == null) {
            throw new IllegalArgumentException("Юнит и поле не могут быть равны нулю");
        }

        if (!isInside(x, y)) {
            return false;
        }

        if (!field.containsUnit(unit))
            return false;

        if (unit.getX() == x && unit.getY() == y) {
            return false;
        }

        double totalCost = 0.0;
        int stepX = unit.getX();
        int stepY = unit.getY();

        while (stepX != x) {
            stepX += Integer.compare(x, stepX);  //Integer.compare return 1 если x > stepX, 0 если равны и -1 аналогично
            Terrain stepTerrain = getTerrain(stepX, stepY);

            if (!stepTerrain.isPassable(unit.getUnitType())) {
                return false;
            }
            if (field.isOccupied(stepX, stepY, unit)) {
                return false;
            }
            double speed = stepTerrain.getSpeedModifier(unit.getUnitType());
            if (speed <= 0) {
                return false;
            }
            totalCost += 1.0 / speed;
        }

        while (stepY != y) {
            stepY += Integer.compare(y, stepY);
            Terrain stepTerrain = getTerrain(stepX, stepY);

            if (!stepTerrain.isPassable(unit.getUnitType())) {
                return false;
            }
            if (field.isOccupied(stepX, stepY, unit)) {
                return false;
            }

            double speed = stepTerrain.getSpeedModifier(unit.getUnitType());
            if (speed <= 0) {
                return false;
            }
            totalCost += 1.0 / speed;
        }

        if (!unit.spendMovePoints(totalCost)) {
            return false;
        }

        unit.move(x, y);
        return true;
    }

    public NeutralObject getNeutralObjectById(int id) {
        for (List<NeutralObject> row : neutralObjects) {
            for (NeutralObject object : row) {
                if (object != null && object.getId() == id) {
                    return object;
                }
            }
        }
        return null;
    }
}
