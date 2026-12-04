package handlers;

import commands.HealCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class HealHandler extends Handler {

    private IGameFacade facade;

    public HealHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();

        if (!input.toLowerCase(Locale.ROOT).startsWith("heal unit")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        Pattern pattern = Pattern.compile(
                "^heal\\s+unit\\s+(\\d+)\\s+target\\s+(\\d+)$"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: heal unit 1 target 2");
            return;
        }

        int healer = Integer.parseInt(matcher.group(1));
        int target = Integer.parseInt(matcher.group(2));

        HealCommand command = new HealCommand(healer, target);
        System.out.println(command.execute(facade));
    }
}