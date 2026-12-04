package handlers;

import commands.ResearchCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ResearchHandler extends Handler {

    private IGameFacade facade;

    public ResearchHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();

        if (!input.toLowerCase(Locale.ROOT).startsWith("research")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        Pattern pattern = Pattern.compile("^research\\s+(\\S+)$");

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: research attack_upgrade");
            return;
        }

        String researchName = matcher.group(1);

        ResearchCommand command = new ResearchCommand(researchName);
        System.out.println(command.execute(facade));
    }
}


