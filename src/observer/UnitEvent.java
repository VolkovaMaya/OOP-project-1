package observer;

import units.Unit;

public class UnitEvent {
    private final String type;
    private final int unitId;
    private final int damage;   //размер урона
    private final long timestamp;      //время возникновения события

    public UnitEvent(String type, int unitId, int damage) {
        this.type = type;
        this.unitId = unitId;
        this.damage = damage;
        this.timestamp = System.currentTimeMillis();
    }

    public String getType() {
        return type;
    }

    public int getUnitId() {
        return unitId;
    }

    public int getDamage() {
        return damage;
    }

    public long getTimestamp() {
        return timestamp;
    }
}
