package strategies;

import units.Unit;

public class MageStrategy implements IInteractionStrategy {

    @Override
    public void apply(Unit unit) {
        unit.getAttack().increase(5);
        System.out.println("Маг получил +5 к атаке");
    }
}