package units;

import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import unitInfo.UnitType;
import units.Mage;
import units.Unit;

public class LightMage extends Mage {
    public LightMage(Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }

    @Override
    public String getType() {
        return "LightMage";
    }

    @Override
    public Unit clone() {
        return new units.LightMage(
                new Health(health.getValue()),
                new Armor(armor.getValue()),
                new Attack(attack.getValue()),
                x,
                y
        );
    }
    @Override
    public UnitType getUnitType() {
        return UnitType.MAGE;
    }
}