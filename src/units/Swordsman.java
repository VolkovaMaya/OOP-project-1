package units;
/*
swordsman - лучник
infantry - пехота
 */

import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import unitInfo.UnitType;

public class Swordsman extends Infantry {
    public Swordsman (Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }

    @Override
    public String getType() {
        return "Swordsman";
    }

    @Override
    public Unit clone() {
        return new Swordsman(
                new Health(health.getValue()),
                new Armor(armor.getValue()),
                new Attack(attack.getValue()),
                x,
                y
        );
    }
    @Override
    public UnitType getUnitType() {
        return UnitType.INFANTRY;
    }
}