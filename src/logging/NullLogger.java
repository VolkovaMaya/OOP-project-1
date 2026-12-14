package logging;

public class NullLogger implements ILogger {

    @Override
    public void log(LogEvent event) {
    }

    @Override
    public void setFormatter(ILogFormatter formatter) {
    }

    @Override
    public void close() {
        // Ресурсов нет, закрывать нечего
    }
}