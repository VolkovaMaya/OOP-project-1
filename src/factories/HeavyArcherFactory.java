package factories;

import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import units.Unit;
import units.HeavyArcher;

public class HeavyArcherFactory extends UnitFactory {
    private final Health health;
    private final Armor armor;
    private final Attack attack;

    public HeavyArcherFactory (Health health, Armor armor, Attack attack) {
        this.health = health;
        this.armor = armor;
        this.attack = attack;
    }

    @Override
    public Unit createUnit(int x, int y) {
        return new HeavyArcher(
                new Health(health.getValue()),
                new Armor(armor.getValue()),
                new Attack(attack.getValue()),
                x, y
        );
    }
}