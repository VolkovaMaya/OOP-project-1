package neutralobjects;

import strategies.IInteractionStrategy;
import units.Unit;
import unitInfo.UnitType;

import java.util.Locale;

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
        if (unit == null) {
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }

        switch (unit.getUnitType()) {
            case INFANTRY -> strategy = infantryStrategy;
            case ARCHER -> strategy = archerStrategy;
            case CAVALRY -> strategy = cavalryStrategy;
            case MAGE -> strategy = mageStrategy;
            default -> throw new IllegalArgumentException("Неподдерживаемый тип юнита для алтаря");
        }

        super.interact(unit);
    }

    @Override
    public String toString() {
        String infName = (infantryStrategy != null) ? infantryStrategy.getClass().getSimpleName() : "none";
        String arcName = (archerStrategy != null) ? archerStrategy.getClass().getSimpleName() : "none";
        String cavName = (cavalryStrategy != null) ? cavalryStrategy.getClass().getSimpleName() : "none";
        String magName = (mageStrategy != null) ? mageStrategy.getClass().getSimpleName() : "none";

        return String.format(
                Locale.ROOT,
                "NeutralObject{type=Altar, id=%d, infantry=%s, archer=%s, cavalry=%s, mage=%s}",
                getId(),
                infName,
                arcName,
                cavName,
                magName
        );
    }
}