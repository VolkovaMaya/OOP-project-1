package commands;
// execute - выполнять
import facade.IGameFacade;

public interface GameCommand {
    String execute(IGameFacade facade);
}