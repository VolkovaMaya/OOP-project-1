package neutralobjects;
//treasure chest - сундук с сокровищами
import base.Base;
import units.Unit;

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
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }
        base.addResources(resources);
        System.out.println("Сундук собран. Получено ресурсов: " + resources);
    }
}