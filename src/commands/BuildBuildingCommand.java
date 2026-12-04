package commands;

import facade.IGameFacade;

public class BuildBuildingCommand implements GameCommand {
    private String type;
    private int x;
    private int y;

    public BuildBuildingCommand(String type, int x, int y) {
        this.type = type;
        this.x = x;
        this.y = y;
    }

    @Override
    public String execute(IGameFacade facade) {
        boolean built = facade.buildBuilding(type, x, y);

        if (!built) {
            return "Не удалось построить здание";
        }

        return "Здание построено: " + type + " (" + x + ", " + y + ")";
    }
}