import java.time.LocalDateTime;

public class LogRecord {

    private DebugLevel debugLevel;
    private LocalDateTime timestamp;
    private String className;
    private String threadName;
    private String log;

    public LogRecord(DebugLevel debugLevel, String className, String log) {
        this.debugLevel = debugLevel;
        this.className = className;
        this.log = log;
        this.threadName = Thread.currentThread().getName();
        this.timestamp = LocalDateTime.now();
    }

    public DebugLevel getDebugLevel() {
        return debugLevel;
    }

    public LocalDateTime getTimestamp() {
        return timestamp;
    }

    public String getClassName() {
        return className;
    }

    public String getThreadName() {
        return threadName;
    }

    public String getLog() {
        return log;
    }
}
