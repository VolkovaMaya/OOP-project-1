package commands;
// distribute resources - распределять ресурсы
import facade.IGameFacade;

public class DistributeResourcesCommand implements GameCommand {
    private String resourceType;
    private String buildingType;
    private int amount;

    public DistributeResourcesCommand(String resourceType, String buildingType, int amount) {
        this.resourceType = resourceType;
        this.buildingType = buildingType;
        this.amount = amount;
    }

    @Override
    public String execute(IGameFacade facade) {
        boolean distributed = facade.distributeResources(
                resourceType, buildingType, amount
        );

        if (!distributed) {
            return "Не удалось распределить ресурсы";
        }

        return "Ресурс " + resourceType + " распределён: "
                + amount + " для здания " + buildingType;
    }
}