public class ConsoleDestination implements Destination {

    private DebugLevel debugLevel;
    private Formatter formatter;

    public ConsoleDestination(DebugLevel debugLevel, Formatter formatter) {
        this.debugLevel = debugLevel;
        this.formatter = formatter;
    }

    public ConsoleDestination() {
        this.debugLevel = DebugLevel.INFO;
        this.formatter = new PlainTextFormatter();
    }

    @Override
    public DebugLevel getDebugLevel() {
        return debugLevel;
    }

    @Override
    public void writeLog(LogRecord logRecord) {
        if(logRecord.getDebugLevel().getSeverity() >= this.debugLevel.getSeverity()) {
            String formattedLog = formatter.format(logRecord);
            System.out.println(formattedLog);
        }
    }
}
