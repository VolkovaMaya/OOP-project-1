package handlers;

import facade.IGameFacade;

import java.util.Locale;

public class SetFormatHandler extends Handler {
    private final IGameFacade facade;

    public SetFormatHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String input) {
        if (input == null) {
            return;
        }

        String trimmed = input.trim();
        String lower = trimmed.toLowerCase(Locale.ROOT);

        if (lower.equals("set_format") || lower.startsWith("set_format ")) {
            String format = trimmed.substring("set_format".length()).trim().toLowerCase(Locale.ROOT);

            switch (format) {
                case "text":
                case "json":
                case "csv":
                    facade.setLogFormat(format);
                    break;
                default:
                    System.out.println("Использование: set_format <text|json|csv>");
                    facade.logWarning("GAME", "Некорректный формат лога в set_format: '" + format + "'");
                    break;
            }
            return;
        }

        if (next != null) {
            next.handle(input);
        }
    }
}