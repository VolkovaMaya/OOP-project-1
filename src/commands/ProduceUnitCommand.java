package commands;
// produce - производить
import facade.IGameFacade;
import units.Unit;

public class ProduceUnitCommand implements GameCommand {
    private String unitType;
    private int buildingID;

    public ProduceUnitCommand(String unitType, int buildingID) {
        this.unitType = unitType;
        this.buildingID = buildingID;
    }

    @Override
    public String execute(IGameFacade facade) {
        Unit unit = facade.produceUnit(unitType, buildingID);

        if (unit == null) {
            return "Не удалось произвести юнита";
        }

        return "Юнит произведён: " + unit.getType() + ", ID: " + unit.getId();
    }
}