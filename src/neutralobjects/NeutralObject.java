package neutralobjects;

import logging.LogEvent;
import logging.LogLevel;
import strategies.IInteractionStrategy;
import units.Unit;
import logging.ILogger;
import logging.NullLogger;

import java.io.PrintStream;
import java.util.Locale;

public abstract class NeutralObject {
    private static int nextId = 1;
    private int id;
    protected IInteractionStrategy strategy;
    private ILogger logger_ = new NullLogger();

    public NeutralObject(IInteractionStrategy strategy) {
        this.id = nextId++;
        this.strategy = strategy;
    }

    public void setLogger(ILogger logger_) {
        this.logger_ = (logger_ != null) ? logger_ : new NullLogger();
    }

    protected ILogger getLogger() {
        return logger_;
    }

    protected String getLogSource() {
        return "ENV";
    }

    public int getId() {
        return id;
    }

    @Override
    public String toString() {
        String strategyName = (strategy != null) ? strategy.getClass().getSimpleName() : "none";
        return String.format(
                Locale.ROOT,
                "NeutralObject{type=%s, id=%d, strategy=%s}",
                getClass().getSimpleName(),
                id,
                strategyName
        );
    }

    public void printTo(PrintStream out) {
        if (out == null) {
            throw new IllegalArgumentException("Поток вывода не может быть равен нулю");
        }
        out.println(this.toString());
    }

    public void logState(ILogger targetLogger, LogLevel level) {
        ILogger activeLogger = (targetLogger != null) ? targetLogger : this.logger_;
        LogLevel effectiveLevel = (level != null) ? level : LogLevel.INFO;
        if (activeLogger != null) {
            activeLogger.log(new LogEvent(effectiveLevel, getLogSource(), this.toString()));
        }
    }

    public void interact(Unit unit) {
        if (unit == null) {
            getLogger().log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Взаимодействие с объектом #" + id + " (" + getClass().getSimpleName() + ") отменено: юнит равен null"
            ));
            throw new IllegalArgumentException("Юнит не может быть равен нулю");
        }

        if (strategy == null) {
            getLogger().log(new LogEvent(
                    LogLevel.WARN,
                    getLogSource(),
                    "Взаимодействие с объектом #" + id + " (" + getClass().getSimpleName() + ") невозможно: стратегия не задана"
            ));
            return;
        }

        strategy.apply(unit);

        getLogger().log(new LogEvent(
                LogLevel.INFO,
                getLogSource(),
                "Объект #" + id + " (" + getClass().getSimpleName() + ", стратегия=" + strategy.getClass().getSimpleName() +
                        ") применил эффект к юниту #" + unit.getId() + " (" + unit.getType() + ")"
        ));
    }
}