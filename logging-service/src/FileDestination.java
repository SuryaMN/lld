import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardOpenOption;

public class FileDestination implements Destination {

    private Path filePath;
    private final Formatter formatter;

    public FileDestination(String filePath) {
        this.formatter = new PlainTextFormatter();
        try{
            this.filePath = Path.of(filePath);
        } catch(Exception e) {
            System.err.println("File path is incorrect");
        }
    }

    @Override
    public DebugLevel getDebugLevel() {
        return DebugLevel.INFO;
    }

    @Override
    public synchronized void writeLog(LogRecord logRecord) {
        String log = formatter.format(logRecord) + System.lineSeparator();
        try {
            Files.writeString(filePath, log,
                    StandardOpenOption.CREATE,
                    StandardOpenOption.APPEND);
        } catch (IOException e) {
            System.err.println("Something went wrong -" +  e);
        }
    }
}
