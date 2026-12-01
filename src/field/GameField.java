package field;

/*
full - полный
field - поле
source field - исходное поле
remove - удалять
iterator — «перечислитель»
 */

import units.Unit;
import factories.UnitFactory;
import java.util.Iterator;
import java.util.ArrayList;
import java.util.NoSuchElementException;

public class GameField implements Iterable<Unit> {
    private int width;
    private int height;
    private int maxUnits;
    private ArrayList<Unit> units;

    public GameField (int width, int height, int maxUnits) {
        if (width <= 0 || height <= 0 || maxUnits < 0) {
            throw new IllegalArgumentException("Некорректные параметры поля");
        }
        this.width = width;
        this.height = height;
        this.maxUnits = maxUnits;
        this.units = new ArrayList<>();
    }

    public int getWidth() {
        return width;
    }

    public int getHeight() {
        return height;
    }

    public int getMaxUnits() {
        return maxUnits;
    }

    //здесь в значении кол-ва юнитов
    public int size() {
        return units.size();
    }

    public boolean isEmpty() {
        return units.isEmpty();
    }

    public Unit getUnit(int index) {
        return units.get(index);
    }

    public boolean isInside(int x, int y) {
        return x >= 0 && x < width &&
                y >= 0 && y < height;
    }

    public void addUnit(int x, int y, Unit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }
        if (containsUnit(unit)) {
            throw new IllegalStateException("Юнит уже на поле");                        //??
        }
        if (!isInside(x, y)) {
            throw new IllegalArgumentException("Юнит находится за пределами поля");
        }
        if (units.size() >= maxUnits) {
            throw new IllegalStateException("Поле заполнено");
        }

        if (isOccupied(x, y, null)) {
            throw new IllegalStateException("Клетка уже занята");
        }

        unit.move(x, y);
        units.add(unit);
    }

    public void addUnit (UnitFactory factory, int x, int y) {
        if (factory == null) {
            throw new IllegalArgumentException("Фабрика не может быть равна нулю");
        }

        Unit unit = factory.createUnit(x, y);
        addUnit(x, y, unit);
    }

    public void addUnit(int index, Unit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }
        if (containsUnit(unit)) {
            throw new IllegalStateException("Юнит уже на поле");
        }
        if (index < 0 || index > units.size()) {
            throw new IndexOutOfBoundsException("Некорректный индекс");
        }
        if (units.size() >= maxUnits) {
            throw new IllegalStateException("Поле заполнено");
        }
        if (!isInside(unit.getX(), unit.getY())) {
            throw new IllegalArgumentException("Юнит находится за пределами поля");
        }

        if (isOccupied(unit.getX(), unit.getY(), null)) {
            throw new IllegalStateException("Клетка уже занята");
        }

        units.add(index, unit);
    }

    public Unit removeUnit(int index) {
        return units.remove(index);
    }

    public boolean removeUnit (int x, int y) {
        for (int i = 0; i < units.size(); i++) {
            Unit unit = units.get(i);
            if (unit.getX() == x && unit.getY() == y) {
                units.remove(i);
                return true;
            }
        }
        return false;
    }

    @Override
    public Iterator<Unit> iterator() {
        return new UnitIterator();
    }

    public GameField (GameField other) {
        if (other == null) {
            throw new IllegalArgumentException("Исходное поле не может быть пустым");
        }
        this.width = other.width;
        this.height = other.height;
        this.maxUnits = other.maxUnits;
        this.units = new ArrayList<>();

        for (Unit unit : other.units) {
            Unit copy = unit.clone();
            addUnit(copy.getX(), copy.getY(), copy);
        }
    }

    public boolean containsUnit(Unit unit) {
        return units.contains(unit);
    }  //на поле ли юнит

    public boolean isOccupied(int x, int y, Unit movingUnit) {
        for (Unit unit : units) {
            if (unit != movingUnit &&
                    unit.getX() == x &&
                    unit.getY() == y) {
                return true;
            }
        }

        return false;
    }

    public void clear() {
        units.clear();
    }

    private class UnitIterator implements Iterator<Unit> {
        private int index = 0;

        @Override
        public boolean hasNext() {
            return index < units.size();
        }

        @Override
        public Unit next() {
            if (!hasNext()) {
                throw new NoSuchElementException();
            }
            return units.get(index++);
        }
    }
}

