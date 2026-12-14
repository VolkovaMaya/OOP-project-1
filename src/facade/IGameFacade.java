package facade;
// target - цель
// collect resource - собирать ресурсы
// heal - лечить
// research - исследовать
// distribute resources - распределять ресурсы
// produce - производить
// stats - статистика
import units.Unit;

public interface IGameFacade {

    void nextTurn();

    Unit createUnit(String type, int x, int y);

    boolean attack(int attacker, int target);

    boolean moveUnit(int unit, int x, int y);

    boolean collectResource(int unit, int source);

    boolean heal(int healer, int target);

    boolean buildBuilding(String type, int x, int y);

    boolean research(String researchName);

    boolean distributeResources(String resourceType, String buildingType, int amount);

    Unit produceUnit(String unitType, int buildingID);

    String getStats(String statsType);

    void setLoggerMode(String mode);

    void setLogFormat(String format);

    void logWarning(String source, String message);
}
