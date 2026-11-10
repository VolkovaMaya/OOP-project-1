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
            throw new IllegalArgumentException("Invalid field parameters");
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
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (!isInside(x, y)) {
            throw new IllegalArgumentException("Unit is outside the field");
        }
        if (units.size() >= maxUnits) {
            throw new IllegalStateException("Field is full");
        }
        unit.move(x, y);
        units.add(unit);
    }

    public void addUnit (UnitFactory factory, int x, int y) {
        if (factory == null) {
            throw new IllegalArgumentException("Factory cannot be null");
        }

        Unit unit = factory.createUnit(x, y);
        addUnit(x, y, unit);
    }

    public void addUnit(int index, Unit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        if (index < 0 || index > units.size()) {
            throw new IndexOutOfBoundsException("Invalid index");
        }
        if (units.size() >= maxUnits) {
            throw new IllegalStateException("Field is full");
        }
        if (!isInside(unit.getX(), unit.getY())) {
            throw new IllegalArgumentException("Unit is outside the field");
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
            throw new IllegalArgumentException("Source field cannot be null");
        }
        this.width = other.width;
        this.height = other.height;
        this.maxUnits = other.maxUnits;
        this.units = new ArrayList<>();

        for (Unit unit : other.units) {
            this.units.add(unit.clone());
        }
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

