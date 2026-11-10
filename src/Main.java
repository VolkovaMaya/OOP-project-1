/*
В данном проекте выбран фабричный метод, а не абстрактная фабрика, потому что абстрактная фабрика служит для создания семейств связанных объектов,
что здесь не требуется, а фабричный метод предназначен для создания отдельных объектов при помощи отдельных классов.
Также были реализованы 6 фабрик (а не 3, как описывалось в условии), что, по моему мнению, лучше демонстрирует фабричный метод,
снижая связность кода, гарантируя легкость добавления новых юнитов и реализуя принцип открытости/закрытости
(иначе пришлось бы вписывать условие if-else или switch-case)
 */

//13:57-14:30
//14:50
import attributes.*;
import factories.*;
import field.*;
import units.*;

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
    }
}