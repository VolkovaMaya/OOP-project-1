package terrain;
//defence - защита
import unitInfo.UnitType;

public interface Terrain {
    boolean isPassable(UnitType type);
    double getSpeedModifier(UnitType type);
    double getDefenseBonus(UnitType type);
}
