package observer;

import units.Unit;

public interface IObserver {
    void onUnitEvent(UnitEvent event);
}
