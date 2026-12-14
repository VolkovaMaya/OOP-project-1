import attributes.*;
import factories.*;
import field.*;
import base.*;
import terrain.*;
import mediator.*;
import facade.*;
import neutralobjects.TreasureChest;

import java.util.List;

public class Scenarios {
    public static void run() {
        runScenario1();
        runScenario2();
        runScenario3();
        runScenario4();
    }

    private static void runScenario1() {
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

        List<String> commands = List.of(
                "set_logger console",
                "set_format text",
                "create unit Spearman at 1,1",
                "create unit LightArcher at 5,6",
                "move unit 1 to 5,5",
                "attack unit 1 target 2"
        );

        System.out.println("Запуск сценария 1");
        for (String cmd : commands) {
            System.out.println("> " + cmd);
            facade.processInput(cmd);
        }
        System.out.println("Сценарий 1 завершён");
    }

    private static void runScenario2() {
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

        List<String> commands = List.of(
                "set_format json",
                "set_logger file",
                "build shelters at 3,3"
        );

        System.out.println("Запуск сценария 2");
        for (String cmd : commands) {
            System.out.println("> " + cmd);
            facade.processInput(cmd);
        }
        System.out.println("Сценарий 2 завершён");
    }

    private static void runScenario3() {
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

        List<String> commands = List.of(
                "set_logger null",
                "create unit Spearman at 2,2",
                "set_logger console",
                "stats"
        );

        System.out.println("Запуск сценария 3");
        for (String cmd : commands) {
            System.out.println("> " + cmd);
            facade.processInput(cmd);
        }
        System.out.println("Сценарий 3 завершён");
    }

    private static void runScenario4() {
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

        List<String> commands = List.of(
                "set_logger console",
                "create unit Spearman at 1,1",
                "set_format csv",
                "gather unit 1 at forest",
                "set_format text",
                "gather unit 1 at forest"
        );

        System.out.println("Запуск сценария 4");
        for (String cmd : commands) {
            System.out.println("> " + cmd);
            facade.processInput(cmd);
        }
        System.out.println("Сценарий 4 завершён");
    }
}