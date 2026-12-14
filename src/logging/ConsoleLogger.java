package logging;

public class ConsoleLogger implements ILogger {
    private ILogFormatter formatter_;

    public ConsoleLogger(ILogFormatter formatter_) {
        if (formatter_ == null) {
            throw new IllegalArgumentException("Форматтер не может быть равен нулю");
        }
        this.formatter_ = formatter_;
    }

    @Override
    public void log(LogEvent event) {
        if (event == null) {
            throw new IllegalArgumentException("Событие не может быть равно нулю");
        }

        System.out.println(formatter_.format(event));
    }

    @Override
    public void setFormatter(ILogFormatter formatter_) {
        if (formatter_ == null) {
            throw new IllegalArgumentException("Форматтер не может быть равен нулю");
        }
        this.formatter_ = formatter_;
    }

    @Override
    public void close() {}
}