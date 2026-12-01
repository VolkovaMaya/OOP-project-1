/*
В данном проекте выбран фабричный метод, а не абстрактная фабрика, потому что абстрактная фабрика служит для создания семейств связанных объектов,
что здесь не требуется, а фабричный метод предназначен для создания отдельных объектов при помощи отдельных классов.
Также были реализованы 6 фабрик (а не 3, как описывалось в условии), что, по моему мнению, лучше демонстрирует фабричный метод,
снижая связность кода, гарантируя легкость добавления новых юнитов и реализуя принцип открытости/закрытости
(иначе пришлось бы вписывать условие if-else или switch-case)
 */

import attributes.*;
import factories.*;
import field.*;
import units.*;
import base.Base;
import terrain.*;
import neutralobjects.*;
import strategies.*;

public class Main {
    public static void main(String[] args) {
        GameField field = new GameField(10, 10, 20);
        UnitFactory lightArcher = new LightArcherFactory (
                new Health(50),
                new Armor(10),
                new Attack(5)
        );
        UnitFactory swordsmanFactory = new SwordsmanFactory(
                new Health(75),
                new Armor(22),
                new Attack(15)
        );
        System.out.println("Сценарий 1: создаем поле и добавляем юнитов");
        field.addUnit(lightArcher, 2, 4);
        field.addUnit(swordsmanFactory, 7, 3);

        System.out.println("Размер поля: " + field.getWidth() + "x" + field.getHeight());
        System.out.println("Максимальное количество юнитов: " + field.getMaxUnits());

        System.out.println("Количество юнитов: " + field.size());
        for (Unit unit : field) {
            System.out.println(
                    unit.getType()
                    + ", здоровье: " + unit.getHealth().getValue()
                    + ", броня: " + unit.getArmor().getValue()
                    + ", атака: " + unit.getAttack().getValue()
                    + ", координаты: (" + unit.getX() + ", " + unit.getY() + ")"
            );
        }

        System.out.println("\nСценарий 2: копируем поле и проверяем на независимость");
        GameField copiedField = new GameField(field);
        copiedField.getUnit(0).getHealth().decrease(30);
        System.out.println("Здоровье в изначальном поле: " + field.getUnit(0).getHealth().getValue());
        System.out.println("Здоровье копии: " + copiedField.getUnit(0).getHealth().getValue());

        System.out.println("\nСценарий 3: обходим юнитов итератором");
        for (Unit unit : field) {
            System.out.println( unit.getType()
                    + " координаты: (" + unit.getX() + ", " + unit.getY() + ")"
            );
        }

        System.out.println("\nСценарий 4: создаём юнита через базу");
        Base base = new Base(500, 10, 20, 100);
        UnitFactory spearmanFactory = new SpearmanFactory(
                new Health(100),
                new Armor(10),
                new Attack(15)
        );
        base.addFactory("Spearman", spearmanFactory);
        Unit spearman = base.createUnit("Spearman", 2, 3);
        System.out.println("Создан юнит: " + spearman.getType());
        base.removeUnit(spearman.getId());
        System.out.println("Количество юнитов на базе: " + base.getUnitsCount());

        System.out.println("\nСценарий 5: создание, перемещение и удаление юнита");

        TerrainMap terrainMap = new TerrainMap(3, 3, field);
        terrainMap.setTerrain(0, 0, new Plains());
        terrainMap.setTerrain(0, 1, new Forest());
        terrainMap.setTerrain(0, 2, new Swamp());

        TreasureChest chest = new TreasureChest(base, 50);
        terrainMap.setNeutralObjectAt(1, 1, chest);
        NeutralObject object = terrainMap.getNeutralObjectAt(1, 1);
        if (object != null) {
            System.out.println("В клетке (1, 1) найден нейтральный объект");
        }

        Unit unit = base.createUnit("Spearman", 0, 0);
        System.out.println("Создан юнит: " + unit.getType());
        System.out.println("Количество юнитов на базе: " + base.getUnitsCount());

        terrainMap.moveUnit(unit, 1, 0);
        terrainMap.moveUnit(unit, 5, 5);
        unit.takeDamage(100);
        System.out.println("Количество юнитов после смерти: " + base.getUnitsCount());
        unit.takeDamage(10);
        System.out.println("Количество юнитов после повторного урона: " + base.getUnitsCount());


        System.out.println("\nСценарий 6: получение ресурсов");
        Unit unit2 = lightArcher.createUnit(2, 5);
        System.out.println("Ресурсы до сбора: " + base.getResource());
        chest.interact(unit2);
        System.out.println("Ресурсы после сбора: " + base.getResource());


        System.out.println("\nСценарий 7: срабатывание ловушки");
        Unit swordsman = swordsmanFactory.createUnit(1, 1);
        Trap trap = new Trap(20);
        System.out.println("Здоровье до ловушки: " + swordsman.getHealth().getValue());
        trap.interact(swordsman);
        System.out.println("Здоровье после ловушки: " + swordsman.getHealth().getValue());

        System.out.println("\nСценарий 8: восстановление здоровья");
        UnitFactory archerFactory = new LightArcherFactory(
                new Health(50),
                new Armor(10),
                new Attack(5)
        );
        Unit archer = archerFactory.createUnit(1, 1);
        archer.getHealth().decrease(30);
        System.out.println("Здоровье до лечения: " + archer.getHealth().getValue());
        EnergySource energySource = new EnergySource(50);
        energySource.interact(archer);
        System.out.println("Здоровье после лечения: " + archer.getHealth().getValue());


        System.out.println("\nСценарий 9: взаимодействие с алтарём");
        Unit testUnit = spearmanFactory.createUnit(0, 0);
        System.out.println("Броня до алтаря: " + testUnit.getArmor().getValue());
        Altar altar = new Altar(
                new InfantryStrategy(),
                new ArcherStrategy(),
                new CavalryStrategy(),
                new MageStrategy()
        );
        altar.interact(testUnit);
        System.out.println("Броня после алтаря: " + testUnit.getArmor().getValue());
    }

}