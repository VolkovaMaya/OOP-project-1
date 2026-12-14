package logging;

public interface ILogger extends AutoCloseable {

    void log(LogEvent event);
    void setFormatter(ILogFormatter formatter);   //меняем формат
    @Override
    default void close() throws Exception {};
}