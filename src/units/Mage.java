package units;

import attributes.Health;
import attributes.Armor;
import attributes.Attack;

public abstract class Mage extends Unit {
    public Mage(Health health, Armor armor, Attack attack, int x, int y) {
        super(health, armor, attack, x, y);
    }
}