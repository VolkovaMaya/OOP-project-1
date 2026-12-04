package commands;
// collect resource - собирать ресурсы
import facade.IGameFacade;

public class CollectResourceCommand implements GameCommand {
    private int unit;
    private int source;

    public CollectResourceCommand(int unit, int source) {
        this.unit = unit;
        this.source = source;
    }

    @Override
    public String execute(IGameFacade facade) {
        boolean collected = facade.collectResource(unit, source);

        if (!collected) {
            return "Не удалось собрать ресурсы";
        }

        return "Сбор ресурсов выполнен";
    }
}
