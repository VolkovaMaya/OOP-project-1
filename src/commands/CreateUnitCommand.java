package commands;

import facade.IGameFacade;
import units.Unit;

public class CreateUnitCommand implements GameCommand {
    private String type;
    private int x;
    private int y;

    public CreateUnitCommand(String type, int x, int y) {
        this.type = type;
        this.x = x;
        this.y = y;
    }

    @Override
    public String execute(IGameFacade facade) {
        Unit unit = facade.createUnit(type, x, y);

        if (unit == null) {
            return "Не удалось создать юнита";
        }

        return "Юнит создан: " + unit.getType() + ", ID: " + unit.getId();
    }
}