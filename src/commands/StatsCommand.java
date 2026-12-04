package commands;

import facade.IGameFacade;

public class StatsCommand implements GameCommand {
    private String statsType;

    public StatsCommand(String statsType) {
        this.statsType = statsType;
    }

    @Override
    public String execute(IGameFacade facade) {
        return facade.getStats(statsType);
    }
}