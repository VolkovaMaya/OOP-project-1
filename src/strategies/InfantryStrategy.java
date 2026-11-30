package strategies;

import units.Unit;

public class InfantryStrategy implements IInteractionStrategy {
    @Override
    public void apply(Unit unit) {
        unit.getArmor().increase(5);
        System.out.println("Пехота получила +5 к броне");
    }
}