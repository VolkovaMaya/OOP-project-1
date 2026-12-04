package commands;

import facade.IGameFacade;

public class ResearchCommand implements GameCommand {
    private String researchName;

    public ResearchCommand (String researchName) {
        this.researchName = researchName;
    }

    @Override
    public String execute(IGameFacade facade) {
        boolean researched = facade.research(researchName);
        if (!researched) {
            return "Не удалось выполнить исследование: " + researchName;
        }

        return "Исследование выполнено: " + researchName;
    }

}
