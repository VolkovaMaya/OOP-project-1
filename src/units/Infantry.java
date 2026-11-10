package units;
//infantry - пехота
import attributes.Health;
import attributes.Armor;
import attributes.Attack;

public abstract class Infantry extends Unit {
    public Infantry(Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }
}
