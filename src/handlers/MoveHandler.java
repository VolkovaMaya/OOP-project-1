package handlers;

import commands.MoveUnitCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class MoveHandler extends Handler {

    private IGameFacade facade;

    public MoveHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();

        if (!input.toLowerCase(Locale.ROOT).startsWith("move unit")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        Pattern pattern = Pattern.compile(
                "^move\\s+unit\\s+(\\d+)\\s+to\\s+(\\d+)\\s*,\\s*(\\d+)$"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: move unit 1 to 5,7");
            return;
        }

        int unit = Integer.parseInt(matcher.group(1));
        int x = Integer.parseInt(matcher.group(2));
        int y = Integer.parseInt(matcher.group(3));

        MoveUnitCommand command = new MoveUnitCommand(unit, x, y);
        System.out.println(command.execute(facade));
    }
}