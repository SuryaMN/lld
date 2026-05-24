public class LoggingServiceMain {

    public static void main(String[] args) {
        AsyncDestination destination = new AsyncDestination(new ConsoleDestination());
        FileDestination fileDestination = new FileDestination("output.log");
        LoggerFactory.addDestination(destination);
        LoggerFactory.addDestination(fileDestination);
        Logger logger = LoggerFactory.getLogger(LoggingServiceMain.class);

        logger.debug("Hello world");
        logger.info("My name is Surya");
        logger.error("Something went wrong!");
        TestClass.print();

        Thread t1 = new Thread(() -> logger.info("Hey this is thread t1"));
        t1.start();
    }
}
