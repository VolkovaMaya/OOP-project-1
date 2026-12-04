package base;

public class Building {
    private String name;
    private int x;
    private int y;
    private int cost;
    private static int nextId = 1;
    private int id;
    private int resources = 0;

    public Building(String name, int x, int y, int cost) {
        this.name = name;
        this.x = x;
        this.y = y;
        this.cost = cost;
        this.id = nextId++;
    }

    public String getName() {
        return name;
    }

    public int getX() {
        return x;
    }

    public int getY() {
        return y;
    }

    public int getCost() {
        return cost;
    }

    public int getId() {
        return id;
    }

    public void addResources(int amount) {
        if (amount < 0) {
            throw new IllegalArgumentException("Количество ресурсов не может быть отрицательным");
        }
        resources += amount;
    }

    public int getResources() {
        return resources;
    }

    public boolean spendResources(int amount) {
        if (amount < 0 || resources < amount) {
            return false;
        }

        resources -= amount;
        return true;
    }
}