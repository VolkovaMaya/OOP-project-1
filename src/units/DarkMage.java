package units;

import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import unitInfo.UnitType;

public class DarkMage extends Mage {
    public DarkMage(Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }

    @Override
    public String getType() {
        return "DarkMage";
    }

    @Override
    public Unit clone() {
        return new DarkMage(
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