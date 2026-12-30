import java.util.concurrent.ThreadFactory;
import java.util.concurrent.atomic.AtomicInteger;

public class CustomThreadFactory implements ThreadFactory {

    private final AtomicInteger counter = new AtomicInteger(1);

    @Override
    public Thread newThread(Runnable task) {

        Thread thread = new Thread(
                task,
                "payment-worker-" + counter.getAndIncrement());

        thread.setDaemon(false);

        return thread;
    }
}
