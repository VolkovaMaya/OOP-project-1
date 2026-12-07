package terrain;

import unitInfo.UnitType;

public class TerrainProxy implements Terrain {

    private Terrain realTerrain;

    public TerrainProxy(Terrain realTerrain) {
        if (realTerrain == null) {
            throw new IllegalArgumentException("Ландшафт не может быть равен нулю");
        }
        this.realTerrain = realTerrain;
    }

    @Override
    public boolean isPassable(UnitType type) {
        boolean passable = realTerrain.isPassable(type);

        if (passable) {
            System.out.println("Проход разрешен");
        } else {
            System.out.println("Проход запрещен");
        }

        return passable;
    }

    @Override
    public double getSpeedModifier(UnitType type) {
        double modifier = realTerrain.getSpeedModifier(type);

        //System.out.println("Модификатор скорости: " + modifier);

        return modifier;
    }

    @Override
    public double getDefenseBonus(UnitType type) {
        double bonus = realTerrain.getDefenseBonus(type);

        System.out.println("Бонус защиты: " + bonus);

        return bonus;
    }
}