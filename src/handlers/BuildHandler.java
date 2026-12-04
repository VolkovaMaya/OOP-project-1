package handlers;

import commands.BuildBuildingCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class BuildHandler extends Handler {

    private IGameFacade facade;

    public BuildHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();

        if (!input.toLowerCase(Locale.ROOT).startsWith("build ")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        // Разбираем тип здания и координаты
        Pattern pattern = Pattern.compile(
                "^build\\s+(\\S+)\\s+at\\s+(\\d+)\\s*,\\s*(\\d+)$"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: build shelters at 3,3");
            return;
        }

        String type = matcher.group(1);
        int x = Integer.parseInt(matcher.group(2));
        int y = Integer.parseInt(matcher.group(3));

        BuildBuildingCommand command = new BuildBuildingCommand(type, x, y);
        System.out.println(command.execute(facade));
    }
}