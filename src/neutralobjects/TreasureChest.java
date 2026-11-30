package neutralobjects;

import base.Base;
import strategies.IInteractionStrategy;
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

    public void collect() {
        base.addResources(resources);
        System.out.println("Сундук собран. Получено ресурсов: " + resources);
    }
}