package observer;

public interface IObservable {
    void subscribe(IObserver observer);

    void unsubscribe(IObserver observer);

    void notify(UnitEvent event);         //отправляет уведы
}
