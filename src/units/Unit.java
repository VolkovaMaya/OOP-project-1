package units;
// reset - сброс
// spend - тратить
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.io.PrintStream;

import attributes.Health;
import attributes.Armor;
import attributes.Attack;
import unitInfo.UnitTypeInfo;
import unitInfo.UnitType;
import observer.IObservable;
import observer.IObserver;
import observer.UnitEvent;
import logging.ILogger;
import logging.LogEvent;
import logging.LogLevel;
import logging.NullLogger;

public abstract class Unit implements IObservable {
    private static int count = 1;
    protected Health health;
    protected Armor armor;
    protected Attack attack;
    protected final int id;
    private ILogger logger_ = new NullLogger();

    public abstract UnitType getUnitType();

    protected int x;
    protected int y;
    private final List<IObserver> observers = new ArrayList<>();
    protected double maxMovePoints = 2.0;
    protected double currentMovePoints = maxMovePoints;

    public Unit(Health health, Armor armor, Attack attack, int x, int y) {
        this.health = health;
        this.armor = armor;
        this.attack = attack;
        this.id = count++;
        this.x = x;
        this.y = y;
    }

    public void setLogger(ILogger logger_) {  //передали логгер
        this.logger_ = (logger_ != null) ? logger_ : new NullLogger();
    }

    protected String getLogSource() {
        return "UNIT:" + id;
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

    public int getY() {
        return y;
    }

    public void move(int x, int y) {
        int oldX = this.x;
        int oldY = this.y;
        this.x = x;
        this.y = y;
        logger_.log(new LogEvent(
                LogLevel.INFO,
                getLogSource(),
                String.format(Locale.ROOT, "Перемещение с (%d, %d) в (%d, %d)", oldX, oldY, this.x, this.y)
        ));
    }

    public abstract String getType();

    public abstract Unit clone();

    public void takeDamage(int damage) {
        if (damage < 0) {
            logger_.log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Попытка нанести отрицательный урон: " + damage
            ));
            throw new IllegalArgumentException("Урон не может быть отрицательным");
        }

        if (health.isZero()) {
            logger_.log(new LogEvent(
                    LogLevel.INFO,
                    getLogSource(),
                    "Юнит уже уничтожен, урон проигнорирован"
            ));
            return;
        }

        int actualDamage = armor.reduceDamage(damage);
        health.decrease(actualDamage);

        logger_.log(new LogEvent(
                LogLevel.INFO,
                getLogSource(),
                String.format("Получен урон %d (входящий %d), осталось HP: %d", actualDamage, damage, health.getValue())
        ));

        notifyDamaged(actualDamage);

        if (health.isZero()) {
            logger_.log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Юнит уничтожен"
            ));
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
            logger_.log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Попытка атаковать пустую цель"
            ));
            throw new IllegalArgumentException("Цель атаки не может быть пустой");
        }

        int rawDamage = attack.getValue();
        logger_.log(new LogEvent(
                LogLevel.INFO,
                getLogSource(),
                String.format("Атакует %s (id=%d) с силой атаки %d", target.getType(), target.getId(), rawDamage)
        ));

        target.takeDamage(rawDamage);
    }

    public double getMaxMovePoints() {
        return maxMovePoints;
    }

    public double getCurrentMovePoints() {
        return currentMovePoints;
    }

    public void resetMovePoints() {
        this.currentMovePoints = getMaxMovePoints();
    }

    public boolean spendMovePoints(double cost) {
        if (cost < 0) {
            logger_.log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    String.format(Locale.ROOT, "Некорректная стоимость очков перемещения: %.2f", cost)
            ));
            return false;
        }

        if (currentMovePoints < cost) {
            logger_.log(new LogEvent(
                    LogLevel.DEBUG,
                    getLogSource(),
                    String.format(Locale.ROOT, "Недостаточно очков перемещения: нужно %.2f, доступно %.2f",
                            cost, currentMovePoints)
            ));
            return false;
        }

        currentMovePoints -= cost;
        return true;
    }

    @Override
    public String toString() {
        return String.format(
                Locale.ROOT,
                "Unit{type=%s, id=%d, x=%d, y=%d, hp=%d, armor=%d, attack=%d, mp=%.2f/%.2f}",
                getType(),
                id,
                x,
                y,
                health.getValue(),
                armor.getValue(),
                attack.getValue(),
                currentMovePoints,
                maxMovePoints
        );
    }

    public void printTo(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Поток вывода не может быть равен нулю");
        }
        out.println(this.toString());
    }

    public void logState(ILogger targetLogger, LogLevel level) {
        ILogger activeLogger = (targetLogger != null) ? targetLogger : this.logger_;
        LogLevel effectiveLevel = (level != null) ? level : LogLevel.INFO;
        if (activeLogger != null) {
            activeLogger.log(new LogEvent(effectiveLevel, getLogSource(), this.toString())); //событие отправили в логгер
        }
    }
}