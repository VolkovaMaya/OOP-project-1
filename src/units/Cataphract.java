package units;

import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import unitInfo.UnitType;

public class Cataphract extends Cavalry {
    public Cataphract(Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }

    @Override
    public String getType() {
        return "Cataphract";
    }

    @Override
    public Unit clone() {
        return new Cataphract(
                new Health(health.getValue()),
                new Armor(armor.getValue()),
                new Attack(attack.getValue()),
                x,
                y
        );
    }
    @Override
    public UnitType getUnitType() {
        return UnitType.CAVALRY;
    }
}