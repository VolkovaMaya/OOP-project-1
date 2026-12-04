package handlers;
//target - цель
import commands.AttackCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class AttackHandler extends Handler {

    private IGameFacade facade;

    public AttackHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();

        if (!input.toLowerCase(Locale.ROOT).startsWith("attack unit")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        Pattern pattern = Pattern.compile(
                "^attack\\s+unit\\s+(\\d+)\\s+target\\s+(\\d+)$"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: attack unit 1 target 2");
            return;
        }

        int attacker = Integer.parseInt(matcher.group(1));
        int target = Integer.parseInt(matcher.group(2));

        AttackCommand command = new AttackCommand(attacker, target);
        System.out.println(command.execute(facade));
    }
}