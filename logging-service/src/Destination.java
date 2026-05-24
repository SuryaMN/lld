public interface Destination {

    DebugLevel getDebugLevel();
    void writeLog(LogRecord logRecord);
}
