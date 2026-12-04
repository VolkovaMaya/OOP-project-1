package handlers;

import commands.ProduceUnitCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ProduceHandler extends Handler {

    private IGameFacade facade;

    public ProduceHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();

        if (!input.toLowerCase(Locale.ROOT).startsWith("produce ")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        Pattern pattern = Pattern.compile(
                "^produce\\s+(\\S+)\\s+in\\s+(\\d+)$"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: produce infantry in 1");
            return;
        }

        String unitType = matcher.group(1);
        int buildingID = Integer.parseInt(matcher.group(2));

        ProduceUnitCommand command = new ProduceUnitCommand(unitType, buildingID);
        System.out.println(command.execute(facade));
    }
}