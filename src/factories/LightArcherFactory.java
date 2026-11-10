package factories;

import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import units.Unit;
import units.LightArcher;

public class LightArcherFactory extends UnitFactory {
    private final Health health;
    private final Armor armor;
    private final Attack attack;

    public LightArcherFactory (Health health, Armor armor, Attack attack) {
        this.health = health;
        this.armor = armor;
        this.attack = attack;
    }

    @Override
    public Unit createUnit(int x, int y) {
        return new LightArcher(
                new Health(health.getValue()),
                new Armor(armor.getValue()),
                new Attack(attack.getValue()),
                x, y
        );
    }
}