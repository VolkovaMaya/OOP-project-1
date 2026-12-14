package facade;

import logging.*;
import mediator.GameMediator;
import units.Unit;
import handlers.*;

import java.io.IOException;
import java.nio.file.Path;

public class GameFacade implements IGameFacade {
    private final GameMediator mediator;
    private final Handler firstHandler;
    private ILogger logger_;
    private ILogFormatter formatter_ = new TextFormatter();

    public GameFacade(GameMediator mediator) {
        this(mediator, new NullLogger());
    }

    public GameFacade(GameMediator mediator, ILogger logger_) {
        if (mediator == null) {
            throw new IllegalArgumentException("Посредник не может быть равен нулю");
        }
        this.mediator = mediator;
        this.logger_ = (logger_ != null) ? logger_ : new NullLogger();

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
        Handler setLogger = new SetLoggerHandler(this);
        Handler setFormat = new SetFormatHandler(this);

        create.setNext(move);
        move.setNext(attack);
        attack.setNext(collect);
        collect.setNext(heal);
        heal.setNext(build);
        build.setNext(research);
        research.setNext(produce);
        produce.setNext(distribute);
        distribute.setNext(setLogger);
        setLogger.setNext(setFormat);
        setFormat.setNext(stats);
        stats.setNext(nextTurn);

        firstHandler = create;
        propagateLogger();
    }

    public void processInput(String input) {       //берет команду и передает первому классу цепочки
        if (input == null || input.trim().isEmpty()) {
            logger_.log(new LogEvent(LogLevel.WARN, "USER", "Пустой ввод пользователя"));
            System.out.println("Команда не может быть пустой");
            return;
        }
        String command = input.trim();
        logger_.log(new LogEvent(LogLevel.INFO, "USER", "Команда пользователя: " + command));
        if (firstHandler != null) {
            firstHandler.handle(command);
        } else {
            logger_.log(new LogEvent(LogLevel.WARN, "GAME", "Цепочка обработчиков не инициализирована"));
        }
    }

    @Override
    public void setLoggerMode(String mode) {
        ILogger newLogger;
        switch (mode) {
            case "console":
                newLogger = new ConsoleLogger(this.formatter_);
                break;
            case "file":
                try {
                    newLogger = new FileLogger(Path.of("game.log"), this.formatter_);
                } catch (IOException e) {
                    logger_.log(new LogEvent(LogLevel.WARN, "GAME",
                            "Не удалось открыть файл лога 'game.log': " + e.getMessage()));
                    return;
                }
                break;
            case "null":
                newLogger = new NullLogger();
                break;
            default:
                logger_.log(new LogEvent(LogLevel.WARN, "GAME", "Неизвестный режим логгера: " + mode));
                return;
        }

        setLogger(newLogger);
        logger_.log(new LogEvent(LogLevel.INFO, "GAME", "Переключён режим логгера: " + mode));
    }

    @Override
    public void setLogFormat(String format) {
        try {
            ILogFormatter newFormatter = LogFormatterFactory.createFormatter(format);
            this.formatter_ = newFormatter;
            this.logger_.setFormatter(newFormatter);
            propagateLogger();
            logger_.log(new LogEvent(LogLevel.INFO, "GAME", "Изменён формат лога: " + format));
        } catch (IllegalArgumentException e) {
            logger_.log(new LogEvent(LogLevel.WARN, "GAME", "Ошибка смены формата лога: " + e.getMessage()));
        }
    }

    @Override
    public void logWarning(String source, String message) {
        logger_.log(new LogEvent(LogLevel.WARN, source, message));
    }

    public void setLogger(ILogger logger_) {
        if (this.logger_ != null && this.logger_ != logger_) {
            try {
                this.logger_.close();
            } catch (Exception e) {
            }
        }
        this.logger_ = (logger_ != null) ? logger_ : new NullLogger();
        propagateLogger();
    }

    private void propagateLogger() {
        if (mediator != null) {
            mediator.setLogger(this.logger_);
        }
    }

    @Override
    public void nextTurn() {
        mediator.nextTurn();
    }

    @Override
    public Unit createUnit(String type, int x, int y) {
        Unit unit = mediator.createUnit(type, x, y);

        return unit;
    }

    @Override
    public boolean moveUnit(int unit, int x, int y) {
        boolean moved = mediator.moveUnit(unit, x, y);

        return moved;
    }

    @Override
    public boolean attack(int attacker, int target) {
        boolean result = mediator.attack(attacker, target);

        return result;
    }

    @Override
    public boolean collectResource(int unit, int source) {
        boolean result = mediator.collectResource(unit, source);

        return result;
    }

    @Override
    public boolean heal(int healer, int target) {
        boolean result = mediator.heal(healer, target);

        return result;
    }

    @Override
    public boolean buildBuilding(String type, int x, int y) {
        boolean built = mediator.buildBuilding(type, x, y);

        return built;
    }

    @Override
    public boolean research(String researchName) {
        boolean done = mediator.research(researchName);

        return done;
    }

    @Override
    public boolean distributeResources(String resourceType, String buildingType, int amount) {
        boolean ok = mediator.distributeResources(resourceType, buildingType, amount);

        return ok;
    }

    @Override
    public Unit produceUnit(String unitType, int buildingID) {
        Unit unit = mediator.produceUnit(unitType, buildingID);

        return unit;
    }

    @Override
    public String getStats(String statsType) {
        logger_.log(new LogEvent(LogLevel.DEBUG, "GAME", "Запрос статистики: " + statsType));
        return mediator.getStats(statsType);
    }
}