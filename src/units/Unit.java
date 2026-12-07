package units;
// reset - сброс
// spend - тратить
import attributes.Health;

import attributes.Armor;
import attributes.Attack;
import unitInfo.UnitTypeInfo;
import unitInfo.UnitType;
import observer.IObservable;
import observer.IObserver;
import observer.UnitEvent;
import java.util.ArrayList;
import java.util.List;

public abstract class Unit implements IObservable{
    private static int count = 1;
    protected Health health;
    protected Armor armor;
    protected Attack attack;
    protected final int id;
    public abstract UnitType getUnitType();
    protected int x;
    protected int y;
    private final List<IObserver> observers = new ArrayList<>();
    protected double maxMovePoints = 2.0;
    protected double currentMovePoints = maxMovePoints;

    public Unit (Health health, Armor armor, Attack attack, int x, int y) {
        this.health = health;
        this.armor = armor;
        this.attack = attack;
        this.id = count++;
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

    public int getId() {
        return id;
    }

    public UnitTypeInfo getTypeInfo() {
        return UnitTypeInfo.getInfo(getUnitType());
    }

    public int getX() {
        return x;
    }

    public int getY() { return y; }

    public void move(int x, int y) {
        this.x = x;
        this.y = y;
    }

    public abstract String getType();

    public abstract Unit clone();

    public void takeDamage(int damage) {
        if (damage < 0) {
            throw new IllegalArgumentException("Урон не может быть отрицательным");
        }

        if (health.isZero()) {
            return;
        }

        int actualDamage = armor.reduceDamage(damage);
        health.decrease(actualDamage);

        notifyDamaged(actualDamage);

        if (health.isZero()) {
            notifyDestroyed();
        }
    }

    @Override
    public void subscribe(IObserver observer) {
        if (observer != null && !observers.contains(observer)) {
            observers.add(observer);
        }
    }

    @Override
    public void unsubscribe(IObserver observer) {
        observers.remove(observer);
    }

    @Override
    public void notify(UnitEvent event) {
        for (IObserver observer : new ArrayList<>(observers)) {
            observer.onUnitEvent(event);
        }
    }

    public void notifyCreated() {
        notify(new UnitEvent("Создан", id, 0));
    }

    protected void notifyDamaged(int damage) {
        notify(new UnitEvent("Получен урон", id, damage));
    }

    protected void notifyDestroyed() {
        notify(new UnitEvent("Убит", id, 0));
    }

    public void attack(Unit target) {
        if (target == null) {
            throw new IllegalArgumentException("Цель атаки не может быть пустой");
        }

        target.takeDamage(attack.getValue());
    }

    public double getMaxMovePoints() { return maxMovePoints; }

    public double getCurrentMovePoints() { return currentMovePoints; }

    public void resetMovePoints() { this.currentMovePoints = getMaxMovePoints(); }

    public boolean spendMovePoints(double cost) {
        if (cost < 0 || currentMovePoints < cost)
            return false;

        currentMovePoints -= cost;
        return true;
    }
