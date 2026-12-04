package handlers;

public abstract class Handler {
    protected Handler next;                       //ссылка на следующий обработчик в цепочке

    public void setNext(Handler next) {
        this.next = next;
    }

    public abstract void handle(String cmd);     //обрабатывает команду
}