package terrain;

import unitInfo.UnitType;

public class Plains implements Terrain {

    @Override
    public boolean isPassable(UnitType type) {
        return true;
    }

    @Override
    public double getSpeedModifier(UnitType type) {
        return 1.0;
    }

    @Override
    public double getDefenseBonus(UnitType type) {
        return 0.0;
    }
}
