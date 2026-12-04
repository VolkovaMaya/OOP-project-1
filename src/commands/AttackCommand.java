package commands;

import facade.IGameFacade;

public class AttackCommand implements GameCommand {
    private int attacker;
    private int target;

    public AttackCommand(int attacker, int target) {
        this.attacker = attacker;
        this.target = target;
    }

    @Override
    public String execute(IGameFacade facade) {
        boolean attacked = facade.attack(attacker, target);

        if (!attacked) {
            return "Не удалось выполнить атаку";
        }

        return "Атака выполнена";
    }
}
