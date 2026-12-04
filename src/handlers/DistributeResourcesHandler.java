package handlers;
// distribute resources - распределить ресурсы
import commands.DistributeResourcesCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class DistributeResourcesHandler extends Handler {

    private IGameFacade facade;

    public DistributeResourcesHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();

        if (!input.toLowerCase(Locale.ROOT).startsWith("distribute ")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        Pattern pattern = Pattern.compile(
                "^distribute\\s+(\\S+)\\s+to\\s+(\\S+)\\s+(\\d+)$"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: distribute wood to shelters 50");
            return;
        }

        String resourceType = matcher.group(1);
        String buildingType = matcher.group(2);
        int amount = Integer.parseInt(matcher.group(3));

        DistributeResourcesCommand command =
                new DistributeResourcesCommand(resourceType, buildingType, amount);

        System.out.println(command.execute(facade));
    }
}