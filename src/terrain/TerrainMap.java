package terrain;
//row - ряд
import java.util.ArrayList;
import java.util.List;
import neutralobjects.NeutralObject;
import units.Unit;

public class TerrainMap {
    private int width;
    private int height;

    private List<List<Terrain>> map;
    private List<List<NeutralObject>> neutralObjects;

    public TerrainMap(int width, int height) {
        if (width <= 0 || height <= 0) {
            throw new IllegalArgumentException("Неверный размер");
        }

        this.width = width;
        this.height = height;
        map = new ArrayList<>();
        neutralObjects = new ArrayList<>();

        for (int y = 0; y < height; y++) {
            List<Terrain> row = new ArrayList<>();
            List<NeutralObject> objectRow = new ArrayList<>();

            for (int x = 0; x < width; x++) {
                row.add(null);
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
        if (!isInside(y, x)) {
            throw new IndexOutOfBoundsException("Неверные координаты");
        }

        return new TerrainProxy(map.get(x).get(y));
    }

    public void setTerrain(int x, int y, Terrain terrain) {
        if (!isInside(y, x)) {
            throw new IndexOutOfBoundsException("Неверные координаты");
        }

        if (terrain == null) {
            throw new IllegalArgumentException("Ландшафт не может быть равен нулю");
        }

        map.get(x).set(y, terrain);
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
        if (unit == null) {
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }

        if (!isInside(x, y)) {
            System.out.println("Координаты за пределами карты");
            return false;
        }

        Terrain destination = getTerrain(y, x);

        if (!destination.isPassable(unit.getUnitType())) {
            System.out.println("Перемещение невозможно");
            return false;
        }

        unit.move(x, y);

        System.out.println("Юнит перемещен на позицию: (" + x + ", " + y + ")");
        return true;
    }
}
