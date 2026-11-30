package terrain;

import unitInfo.UnitType;

public class Forest implements Terrain {

    @Override
    public boolean isPassable(UnitType type) {
        return true;
    }

    @Override
    public double getSpeedModifier(UnitType type) {
        switch (type) {
            case INFANTRY:
                return 0.8;
            case ARCHER:
                return 0.9;
            case CAVALRY:
                return 0.6;
            case MAGE:
                return 1.0;
            default:
                return 1.0;
        }
    }

    @Override
    public double getDefenseBonus(UnitType type) {
        switch (type) {
            case INFANTRY:
                return 0.2;
            case ARCHER:
                return 0.1;
            default:
                return 0.0;
        }
    }
}
