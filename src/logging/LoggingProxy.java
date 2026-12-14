package logging;

import java.io.IOException;
import java.nio.file.Path;

public class LoggingProxy implements ILogger {
    private ILogger currentLogger_;
    private ILogFormatter formatter_;

    public LoggingProxy(ILogger initialLogger, ILogFormatter formatter) {
        this.currentLogger_ = (initialLogger != null) ? initialLogger : new NullLogger();
        this.formatter_ = formatter;
    }

    public void setLogger(ILogger logger) {
        this.currentLogger_ = (logger != null) ? logger : new NullLogger();
        if (this.formatter_ != null) {
            this.currentLogger_.setFormatter(this.formatter_);
        }
    }

    public ILogger getLogger() {
        return currentLogger_;
    }

    @Override
    public void setFormatter(ILogFormatter formatter) {
        this.formatter_ = formatter;
        if (currentLogger_ != null) {
            currentLogger_.setFormatter(formatter);
        }
    }

    public ILogFormatter getFormatter() {
        return formatter_;
    }

    public void log(LogLevel level, String source, String message) {
        if (currentLogger_ == null) {
            return;
        }
        LogEvent event = new LogEvent(level, source, message);
        log(event);
    }

    @Override
    public void log(LogEvent event) {
        if (event == null || currentLogger_ == null) {
            return;
        }

        currentLogger_.log(event);
    }

    public void setLoggerFromString(String type) {
        if (type == null) {
            return;
        }
        switch (type.trim().toLowerCase()) {
            case "console": {
                ILogFormatter targetFormatter = (this.formatter_ != null)
                        ? this.formatter_
                        : new TextFormatter();
                setLogger(new ConsoleLogger(targetFormatter));
                break;
            }
            case "file": {
                ILogFormatter targetFormatter = (this.formatter_ != null)
                        ? this.formatter_
                        : new TextFormatter();
                try {
                    setLogger(new FileLogger(Path.of("game.log"), targetFormatter));
                } catch (IOException e) {
                }
                break;
            }
            case "null":
            case "none":
                setLogger(new NullLogger());
                break;
            default:
                break;
        }
    }

    public void setFormatterFromString(String type) {
        if (type == null) {
            return;
        }
        switch (type.trim().toLowerCase()) {
            case "text":
                setFormatter(new TextFormatter());
                break;
            case "json":
                setFormatter(new JsonFormatter());
                break;
            case "csv":
                setFormatter(new CsvFormatter());
                break;
            default:
                break;
        }
    }

    @Override
    public void close() throws Exception {
        if (currentLogger_ != null) {
            currentLogger_.close();
        }
    }
}