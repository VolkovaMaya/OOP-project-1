package terrain;

import unitInfo.UnitType;

public class Swamp implements Terrain {

    @Override
    public boolean isPassable(UnitType type) {
        return type != UnitType.CAVALRY;
    }

    @Override
    public double getSpeedModifier(UnitType type) {
        switch (type) {
            case INFANTRY:
                return 0.7;
            case ARCHER:
                return 0.8;
            default:
                return 1.0;
        }
    }

    @Override
    public double getDefenseBonus(UnitType type) {
        return 0.0;
    }
}
