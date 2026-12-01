package strategies;

import units.Unit;

public class MageStrategy implements IInteractionStrategy {

    @Override
    public void apply(Unit unit) {
        unit.getAttack().increase(10);
        System.out.println("Маг получил +10 к атаке");
    }
}