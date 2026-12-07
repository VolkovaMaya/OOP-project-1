package facade;

import mediator.GameMediator;
import units.Unit;
import handlers.*;

public class GameFacade implements IGameFacade {
    private GameMediator mediator;
    private Handler firstHandler;

    public GameFacade(GameMediator mediator) {
        if (mediator == null) {
            throw new IllegalArgumentException("Посредник не может быть равен нулю");
        }
        this.mediator = mediator;

        Handler create = new CreateHandler(this);
        Handler move = new MoveHandler(this);
        Handler attack = new AttackHandler(this);
        Handler collect = new CollectHandler(this);
        Handler heal = new HealHandler(this);
        Handler build = new BuildHandler(this);
        Handler research = new ResearchHandler(this);
        Handler produce = new ProduceHandler(this);
        Handler distribute = new DistributeResourcesHandler(this);
        Handler stats = new StatsHandler(this);
        Handler nextTurn = new NextTurnHandler(this);

        create.setNext(move);
        move.setNext(attack);
        attack.setNext(collect);
        collect.setNext(heal);
        heal.setNext(build);
        build.setNext(research);
        research.setNext(produce);
        produce.setNext(distribute);
        distribute.setNext(stats);
        stats.setNext(nextTurn);

        firstHandler = create;
    }

    public void processInput(String input) {       //берет команду и передает первому классу цепочки
        if (input == null || input.trim().isEmpty()) {
            System.out.println("Команда не может быть пустой");
            return;
        }
        firstHandler.handle(input);
    }

    @Override
    public void nextTurn() {
        mediator.nextTurn();
    }

    @Override
    public Unit createUnit(String type, int x, int y) {
        return mediator.createUnit(type, x, y);
    }

    @Override
    public boolean moveUnit(int unit, int x, int y) {
        return mediator.moveUnit(unit, x, y);
    }

    @Override
    public boolean attack(int attacker, int target) {
        return mediator.attack(attacker, target);
    }

    @Override
    public boolean collectResource(int unit, int source) {
        return mediator.collectResource(unit, source);
    }

    @Override
    public boolean heal(int healer, int target) {
        return mediator.heal(healer, target);
    }

    @Override
    public boolean buildBuilding(String type, int x, int y) {
        return mediator.buildBuilding(type, x, y);
    }

    @Override
    public boolean research(String researchName) {
        return mediator.research(researchName);
    }

    @Override
    public boolean distributeResources(String resourceType, String buildingType, int amount) {
        return mediator.distributeResources(resourceType, buildingType, amount);
    }

    @Override
    public Unit produceUnit(String unitType, int buildingID) {
        return mediator.produceUnit(unitType, buildingID);
    }

    @Override
    public String getStats(String statsType) {
        return mediator.getStats(statsType);
    }
}