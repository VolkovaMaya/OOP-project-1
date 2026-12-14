package handlers;
// trimmed - подрезаннный (в данном контексте обрезанная строка)
import facade.IGameFacade;

public class NextTurnHandler extends Handler {
    private IGameFacade facade;

    public NextTurnHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String input) {
        String trimmed = input.trim().toLowerCase();

        if (trimmed.equals("next turn") || trimmed.equals("turn")) {
            facade.nextTurn();
            return;
        }

        if (next != null) {
            next.handle(input);
        }
    }
}