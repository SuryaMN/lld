public class PlainTextFormatter implements Formatter{
    @Override
    public String format(LogRecord logRecord) {
        return logRecord.getTimestamp() +
                " " +
                logRecord.getDebugLevel() +
                " --- " +
                " [" +
                logRecord.getThreadName() +
                "] " +
                logRecord.getClassName() +
                " : " +
                logRecord.getLog();
    }
}
