package commands;

import facade.IGameFacade;

public class MoveUnitCommand implements GameCommand {
    private int unit;
    private int x;
    private int y;

    public MoveUnitCommand(int unit, int x, int y) {
        this.unit = unit;
        this.x = x;
        this.y = y;
    }

    @Override
    public String execute(IGameFacade facade) {
        boolean moved = facade.moveUnit(unit, x, y);

        if (!moved) {
            return "Не удалось переместить юнита";
        }

        return "Юнит перемещён в координаты: " + x + ", " + y;
    }
}