package neutralobjects;

import strategies.IInteractionStrategy;
import units.Unit;

public abstract class NeutralObject {
    private static int nextId = 1;
    private int id;
    protected IInteractionStrategy strategy;

    public NeutralObject(IInteractionStrategy strategy) {
        this.id = nextId++;
        this.strategy = strategy;
    }

    public int getId() {
        return id;
    }

    public void interact(Unit unit) {
        strategy.apply(unit);
    }
}