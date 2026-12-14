import attributes.*;
import factories.*;
import field.*;
import base.*;
import terrain.*;
import mediator.*;
import facade.*;
import neutralobjects.TreasureChest;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        GameField field = new GameField(10, 10, 20);
        Base base = new Base(500, 10, 20, 100);

        base.addFactory("Spearman", new SpearmanFactory(
                new Health(100),
                new Armor(10),
                new Attack(15)
        ));

        base.addFactory("LightArcher", new LightArcherFactory(
                new Health(50),
                new Armor(10),
                new Attack(5)
        ));

        TerrainMap terrainMap = new TerrainMap(10, 10, field);
        terrainMap.setNeutralObjectAt(4, 4, new TreasureChest(base, 50));

        GameMediator mediator = new GameMediator(base, field, terrainMap);
        GameFacade facade = new GameFacade(mediator);

        Scanner scanner = new Scanner(System.in);

        System.out.println("Игра запущена.");
        System.out.println("Введите exit для выхода");

        Scenarios.run();



        while (true) {
            System.out.print("> ");
            String input = scanner.nextLine();
            if (input.equalsIgnoreCase("exit")) {
                break;
            }
            facade.processInput(input);
        }




        scanner.close();
    }
}