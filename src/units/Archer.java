package units;
//archer - лучник
import attributes.Health;
import attributes.Armor;
import attributes.Attack;

public abstract class Archer extends Unit {
    public Archer(Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }
}