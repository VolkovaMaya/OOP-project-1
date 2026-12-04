package handlers;
// collect - собирать
import commands.CollectResourceCommand;
import facade.IGameFacade;

import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
//говорит юниту собрать ресурсы из какого-нибудь объекта на карте
public class CollectHandler extends Handler {

    private IGameFacade facade;

    public CollectHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();

        if (!input.toLowerCase(Locale.ROOT).startsWith("collect unit")) {
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");
            }
            return;
        }

        Pattern pattern = Pattern.compile(
                "^collect\\s+unit\\s+(\\d+)\\s+from\\s+(\\d+)$"
        );

        Matcher matcher = pattern.matcher(input);

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: collect unit 1 from 1");
            return;
        }

        int unit = Integer.parseInt(matcher.group(1));
        int source = Integer.parseInt(matcher.group(2));

        CollectResourceCommand command = new CollectResourceCommand(unit, source);
        System.out.println(command.execute(facade));
    }
}