package strategies;

import units.Unit;

public class ArcherStrategy implements IInteractionStrategy {

    @Override
    public void apply(Unit unit) {
        unit.getAttack().increase(5);
        System.out.println("Лучник получил +5 к атаке");
    }
}