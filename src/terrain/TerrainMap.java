package terrain;
// row - ряд
import java.util.ArrayList;
import java.util.List;
import neutralobjects.NeutralObject;
import units.Unit;
import field.GameField;

public class TerrainMap {
    private int width;
    private int height;
    private GameField field;

    private List<List<Terrain>> map;
    private List<List<NeutralObject>> neutralObjects;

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

    public Terrain getTerrain(int x, int y) {
        if (!isInside(x, y)) {
            throw new IndexOutOfBoundsException("Неверные координаты");
        }

        return new TerrainProxy(map.get(y).get(x));
    }

    public void setTerrain(int x, int y, Terrain terrain) {
        if (!isInside(x, y)) {
            throw new IndexOutOfBoundsException("Неверные координаты");
        }

        if (terrain == null) {
            throw new IllegalArgumentException("Ландшафт не может быть равен нулю");
        }

        map.get(y).set(x, terrain);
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
            System.out.println("Координаты за пределами карты");
            return false;
        }

        if (!field.containsUnit(unit))
            return false;

        Terrain destination = getTerrain(x, y);

        if (!destination.isPassable(unit.getUnitType())) {
            System.out.println("Перемещение невозможно");
            return false;
        }

        if (field.isOccupied(x, y, unit)) {
            System.out.println("Клетка занята");
            return false;
        }

        unit.move(x, y);

        System.out.println("Юнит перемещен на позицию: (" + x + ", " + y + ")");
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
