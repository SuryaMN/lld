import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class RateLimiterMain {
    public static void main(String[] args) throws InterruptedException {

        RateLimiterController controller = new RateLimiterController();

        String client1 = "client1";
        int nThreads = 2;
        ExecutorService service = Executors.newFixedThreadPool(nThreads);

        Runnable runnableWithSleep = new Runnable() {
            @Override
            public void run() {
                for(int i=1; i<=5; i++) {
                    try {
                        Thread.sleep(500);
                    } catch (InterruptedException e) {
                        throw new RuntimeException(e);
                    }
                    controller.processRequest("/demo", client1);
                }
            }
        };
        Runnable runnableWithoutSleep = new Runnable() {
            @Override
            public void run() {
                for(int i=1; i<=5; i++) {
                    controller.processRequest("/demo", client1);
                }
            }
        };

        for(int i=1; i<=nThreads; i++) {
            service.submit(runnableWithoutSleep);
        }
        for(int i=1; i<=nThreads; i++) {
            service.submit(runnableWithSleep);
        }

        service.shutdown();
    }
}
