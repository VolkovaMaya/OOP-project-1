package neutralobjects;

import strategies.IInteractionStrategy;
import units.Unit;
import unitInfo.UnitType;

public class Altar extends NeutralObject {

    private IInteractionStrategy infantryStrategy;
    private IInteractionStrategy archerStrategy;
    private IInteractionStrategy cavalryStrategy;
    private IInteractionStrategy mageStrategy;


    public Altar(
            IInteractionStrategy infantryStrategy,
            IInteractionStrategy archerStrategy,
            IInteractionStrategy cavalryStrategy,
            IInteractionStrategy mageStrategy) {

        super(infantryStrategy);

        this.infantryStrategy = infantryStrategy;
        this.archerStrategy = archerStrategy;
        this.cavalryStrategy = cavalryStrategy;
        this.mageStrategy = mageStrategy;

    }

    @Override
    public void interact(Unit unit) {
        switch (unit.getUnitType()) {
            case INFANTRY:
                strategy = infantryStrategy;
                break;

            case ARCHER:
                strategy = archerStrategy;
                break;

            case CAVALRY:
                strategy = cavalryStrategy;
                break;

            case MAGE:
                strategy = mageStrategy;
                break;

            default:
                throw new IllegalArgumentException( "Неподдерживаемый тип юнита для алтаря");
        }

        super.interact(unit);
    }
    public void empower(Unit unit) {
        if (unit == null) {
            throw new IllegalArgumentException("Unit cannot be null");
        }
        interact(unit);
    }
}