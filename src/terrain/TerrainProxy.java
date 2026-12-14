package terrain;

import unitInfo.UnitType;
import logging.*;
import java.util.Locale;

public class TerrainProxy implements Terrain {

    private Terrain realTerrain;
    private ILogger logger_ = new NullLogger();

    public TerrainProxy(Terrain realTerrain) {
        if (realTerrain == null) {
            throw new IllegalArgumentException("Ландшафт не может быть равен нулю");
        }
        this.realTerrain = realTerrain;
    }

    public void setLogger(ILogger logger_) {
        this.logger_ = (logger_ != null) ? logger_ : new NullLogger();
    }

    @Override
    public boolean isPassable(UnitType type) {
        boolean passable = realTerrain.isPassable(type);

        logger_.log(new LogEvent(
                LogLevel.DEBUG,
                "ENV",
                "Проверка проходимости для " + type + " (" + realTerrain.getClass().getSimpleName() +
                        "): " + (passable ? "разрешен" : "запрещен")
        ));

        return passable;
    }

    @Override
    public double getSpeedModifier(UnitType type) {
        double modifier = realTerrain.getSpeedModifier(type);
        return modifier;
    }

    @Override
    public double getDefenseBonus(UnitType type) {
        double bonus = realTerrain.getDefenseBonus(type);

        logger_.log(new LogEvent(
                LogLevel.DEBUG,
                "ENV",
                String.format(Locale.ROOT, "Бонус защиты для %s (%s): %.2f",
                        type, realTerrain.getClass().getSimpleName(), bonus)
        ));

        return bonus;
    }
}