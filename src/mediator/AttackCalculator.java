package mediator;
// MULTIPLIER - множитель
// CHANCE - шанс
// initial - изначальный
// apply - применять
// defense - защита
import terrain.Terrain;
import terrain.TerrainMap;
import units.Unit;

import java.util.Random;

public class AttackCalculator {
    private static final double CRITICAL_CHANCE = 0.20;
    private static final double CRITICAL_MULTIPLIER = 1.5;   // +50% к урону при крите
    private final Random random = new Random();

    public static class AttackCalculatorResult {
        private final int initialDamage;
        private final int finalDamage;
        private final boolean critical;
        private final boolean targetDestroyed;

        public AttackCalculatorResult (int initialDamage, int finalDamage, boolean critical, boolean targetDestroyed) {
            this.initialDamage = initialDamage;
            this.finalDamage = finalDamage;
            this.critical = critical;
            this.targetDestroyed = targetDestroyed;
        }

        public int getInitialDamage() {
            return initialDamage;
        }

        public int getFinalDamage() {
            return finalDamage;
        }

        public boolean isCritical() {
            return critical;
        }

        public boolean isTargetDestroyed() {
            return targetDestroyed;
        }
    }

    public AttackCalculatorResult applyDamage(Unit attacker, Unit target, TerrainMap terrainMap) {
        if (attacker == null || target == null) {
            throw new IllegalArgumentException("Юниты не могут быть равными нулю");
        }

        double damage = attacker.getAttack().getValue();

        boolean critical = random.nextDouble() < CRITICAL_CHANCE;
        if (critical) {
            damage *= CRITICAL_MULTIPLIER;
        }

        if (terrainMap != null) {
            Terrain targetTerrain = terrainMap.getTerrain(target.getX(), target.getY());
            double defenseBonus = targetTerrain.getDefenseBonus(target.getUnitType());
            if (defenseBonus > 0) {
                damage *= (1.0 - defenseBonus);
            }
        }

        int calculatedDamage = Math.max(1, (int) Math.round(damage)); //хотя бы единица урона
        int healthBefore = target.getHealth().getValue();

        target.takeDamage(calculatedDamage);

        int actualDamage = healthBefore - target.getHealth().getValue();
        boolean destroyed = target.getHealth().isZero();

        return new AttackCalculatorResult(calculatedDamage, actualDamage, critical, destroyed);
    }
}