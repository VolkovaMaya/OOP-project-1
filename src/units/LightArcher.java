package units;
/*
LightArcher - легкий лучник
 */
import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import unitInfo.UnitType;

public class LightArcher extends Archer {
    public LightArcher(Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }

    @Override
    public String getType() {
        return "LightArcher";
    }

    @Override
    public Unit clone() {
        return new LightArcher(
                new Health(health.getValue()),
                new Armor(armor.getValue()),
                new Attack(attack.getValue()),
                x,
                y
        );
    }
    @Override
    public UnitType getUnitType() {
        return UnitType.ARCHER;
    }
}