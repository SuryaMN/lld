import java.sql.Array;
import java.util.concurrent.*;

public class AsyncDestination implements Destination {

    private final Destination wrappedDestination;
    private final BlockingQueue<LogRecord> queue;
    private final ExecutorService executorService;

    public AsyncDestination(Destination wrappedDestination) {
        this.wrappedDestination = wrappedDestination;
        this.queue =  new ArrayBlockingQueue<>(1000);
        this.executorService = Executors.newSingleThreadExecutor();
        startWorker();
    }

    @Override
    public DebugLevel getDebugLevel() {
        return wrappedDestination.getDebugLevel();
    }

    @Override
    public void writeLog(LogRecord logRecord) {
        boolean success = queue.offer(logRecord);
        if(!success) {
            System.err.println("Log queue full! Dropping log:" + logRecord.getLog());
        }
    }

    private void startWorker() {
        executorService.submit(() -> {
            while(true) {
                LogRecord item = queue.take();
                wrappedDestination.writeLog(item);
            }
        });
    }
}
