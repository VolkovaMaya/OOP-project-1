package neutralobjects;

import strategies.IInteractionStrategy;
import units.Unit;

public abstract class NeutralObject {

    protected IInteractionStrategy strategy;

    public NeutralObject(IInteractionStrategy strategy) {
        this.strategy = strategy;
    }

    public void interact(Unit unit) {
        strategy.apply(unit);
    }
}