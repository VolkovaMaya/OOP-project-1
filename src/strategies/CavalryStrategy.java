package strategies;

import units.Unit;

public class CavalryStrategy implements IInteractionStrategy {

    @Override
    public void apply(Unit unit) {
        unit.getHealth().increase(10);
        System.out.println("Кавалерия восстановила до 10 здоровья");
    }
}