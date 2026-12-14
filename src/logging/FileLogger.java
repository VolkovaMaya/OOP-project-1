package logging;
// Path - путь
import java.io.BufferedWriter;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileLogger implements ILogger {
    private final Path filePath_;
    private final BufferedWriter writer_;
    private ILogFormatter formatter_;
    private boolean closed_ = false;

    public FileLogger(Path filePath, ILogFormatter formatter) throws IOException {
        if (filePath == null) {
            throw new IllegalArgumentException("Путь к файлу не может быть равен нулю");
        }
        if (formatter == null) {
            throw new IllegalArgumentException("Форматтер не может быть равен нулю");
        }

        this.filePath_ = filePath;
        this.formatter_ = formatter;

        //toAbsolutePath() возвращает полный путь от корня файловой системы
        //getParent() берёт путь к папке, в которой лежит файл
        Path directory = filePath.toAbsolutePath().getParent();
        if (directory != null) {
            Files.createDirectories(directory);  //создает папку
        }

        this.writer_ = Files.newBufferedWriter(
                filePath,    //куда пишем
                StandardCharsets.UTF_8,
                StandardOpenOption.CREATE, //создает файл (если его нет)
                StandardOpenOption.APPEND  //добавление в конец файла
        );
    }

    @Override
    public void log(LogEvent event) {
        if (closed_) {
            throw new IllegalStateException("FileLogger уже закрыт");
        }

        if (event == null) {
            throw new IllegalArgumentException("Событие не может быть равно нулю");
        }

        try {
            writer_.write(formatter_.format(event));  //положили в буфер строку
            writer_.newLine();
            writer_.flush(); //перемещаем строки в файл
        } catch (IOException e) {
            throw new IllegalStateException("Ошибка записи в файл лога: " + filePath_, e);
        }
    }

    @Override
    public void setFormatter(ILogFormatter formatter) {
        if (closed_) {
            throw new IllegalStateException("FileLogger уже закрыт");
        }
        if (formatter == null) {
            throw new IllegalArgumentException("Форматтер не может быть равен нулю");
        }
        this.formatter_ = formatter;
    }

    @Override
    public void close() throws IOException {
        if (closed_) {
            return;
        }
        closed_ = true;
        writer_.close();
    }
}