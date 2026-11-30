package units;
/*
spearman - копейщик
 */
import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import unitInfo.UnitType;

public class Spearman extends Infantry {
    public Spearman(Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }

    @Override
    public String getType() {
        return "Spearman";
    }

    @Override
    public Unit clone() {
        return new Spearman(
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