import java.util.List;

public class Logger {

    private String className;
    private List<Destination> destinations;

    public Logger(String className, List<Destination> destinations) {
        this.className = className;
        this.destinations = destinations;
    }

    public String getClassName() {
        return className;
    }

    private void writeLog(LogRecord logRecord) {
        for (Destination dest: destinations) {
            dest.writeLog(logRecord);
        }
    }

    public void info(String log) {
        LogRecord logRecord = new LogRecord(DebugLevel.INFO, this.getClassName(), log);
        writeLog(logRecord);
    }
    public void debug(String log) {
        LogRecord logRecord = new LogRecord(DebugLevel.DEBUG, this.getClassName(), log);
        writeLog(logRecord);
    }
    public void warn(String log) {
        LogRecord logRecord = new LogRecord(DebugLevel.WARN, this.getClassName(), log);
        writeLog(logRecord);
    }
    public void error(String log) {
        LogRecord logRecord = new LogRecord(DebugLevel.ERROR, this.getClassName(), log);
        writeLog(logRecord);
    }
    public void fatal(String log) {
        LogRecord logRecord = new LogRecord(DebugLevel.FATAL, this.getClassName(), log);
        writeLog(logRecord);
    }
}
