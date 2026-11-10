package units;

import attributes.Health;
import attributes.Armor;
import attributes.Attack;

public abstract class Unit {
    protected Health health;
    protected Armor armor;
    protected Attack attack;

    protected int x;
    protected int y;

    public Unit (Health health, Armor armor, Attack attack, int x, int y) {
        this.health = health;
        this.armor = armor;
        this.attack = attack;
        this.x = x;
        this.y = y;
    }

    public Health getHealth() {
        return health;
    }

    public Armor getArmor() {
        return armor;
    }

    public Attack getAttack() {
        return attack;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract String getType();

    public abstract Unit clone();
}


