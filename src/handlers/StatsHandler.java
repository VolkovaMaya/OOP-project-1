package handlers;

import commands.StatsCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StatsHandler extends Handler {

    private IGameFacade facade;

    public StatsHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim().toLowerCase(Locale.ROOT);

        if (!input.startsWith("stats")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        Pattern pattern = Pattern.compile(
                "^stats(\\s+(units|buildings|resources))?$"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println(
                    "Неверный формат команды. Используйте: stats, stats units, stats buildings или stats resources"
            );
            return;
        }

        String statsType = matcher.group(2);

        StatsCommand command = new StatsCommand(statsType);
        System.out.println(command.execute(facade));
    }
}