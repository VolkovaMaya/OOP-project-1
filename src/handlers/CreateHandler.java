package handlers;
/*
^ Начало строки
\\s+ Один или несколько пробелов
(\\S+) Тип юнита (infantry)
(\\d+) Число (координата)
\\s* Любое кол-во пробелов (даже ноль)
$ Конец строки
 */
import commands.CreateUnitCommand;
import facade.IGameFacade;

import java.util.Locale;   //регистпы поменять автоматически при необходимости
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class CreateHandler extends Handler {

    private IGameFacade facade;

    public CreateHandler(IGameFacade facade) {
        this.facade = facade;
    }

    @Override
    public void handle(String cmd) {
        String input = cmd.trim();                            //trim удаляет лишние пробелы
        //например, create unit infantry at 5,5
        if (!input.toLowerCase(Locale.ROOT).startsWith("create unit")) {
        //toLowerCase(Locale.ROOT) переводит строку в нижний регистр
        //startsWith("...") проверяет, начинается ли строка с ...
            if (next != null) {
                next.handle(cmd);
            } else {
                System.out.println("Неизвестная команда");   //некому передать запрос
            }
            return;
        }

        Pattern pattern = Pattern.compile(
                "^create\\s+unit\\s+(\\S+)\\s+at\\s+(\\d+)\\s*,\\s*(\\d+)$"
        );

        Matcher matcher = pattern.matcher(input);  //проверяем строку на соответствие шаблону

        if (!matcher.matches()) {
            System.out.println("Неверный формат команды. Пример: create unit infantry at 10,10");
            return;
        }

        String type = matcher.group(1);
        int x = Integer.parseInt(matcher.group(2));        //преобразуем строку в число
        int y = Integer.parseInt(matcher.group(3));

        CreateUnitCommand command = new CreateUnitCommand(type, x, y);
        System.out.println(command.execute(facade));
    }
}