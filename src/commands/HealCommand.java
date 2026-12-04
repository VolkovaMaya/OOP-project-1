package commands;
// heal - лечить
import facade.IGameFacade;

public class HealCommand implements GameCommand {
    private int healer;
    private int target;

    public HealCommand (int healer, int target) {
        this.healer = healer;
        this.target = target;
    }

    @Override
    public String execute(IGameFacade facade) {
        boolean healed = facade.heal(healer, target);
        if (!healed) {
            return "Не удалось восстановить здоровье юнита";
        }

        return "Здоровье юнита восстановлено";
    }

}
