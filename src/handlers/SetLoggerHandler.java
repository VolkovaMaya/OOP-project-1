package handlers;

import facade.IGameFacade;

import java.util.Locale;

public class SetLoggerHandler extends Handler {
    private final IGameFacade facade;

    public SetLoggerHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String input) {
        if (input == null) {
            return;
        }

        String trimmed = input.trim();
        String lower = trimmed.toLowerCase(Locale.ROOT);

        if (lower.equals("set_logger") || lower.startsWith("set_logger ")) {
            String mode = trimmed.substring("set_logger".length()).trim().toLowerCase(Locale.ROOT);

            switch (mode) {
                case "console":
                case "file":
                case "null":
                    facade.setLoggerMode(mode);
                    break;
                default:
                    System.out.println("Использование: set_logger <console|file|null>");
                    facade.logWarning("GAME", "Некорректные аргументы команды set_logger: '" + mode + "'");
                    break;
            }
            return;
        }

        if (next != null) {
            next.handle(input);
        }
    }
}