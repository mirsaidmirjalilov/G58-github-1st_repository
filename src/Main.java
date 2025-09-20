import java.util.Date;
import java.util.concurrent.Executors;
import java.util.concurrent.ScheduledExecutorService;
import java.util.concurrent.TimeUnit;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        //m1();
        //m2();
        //m3();
        System.out.println("added one sout");
        System.out.println("added one sout2");
    }

    private static void m3() throws InterruptedException {
        var executor = Executors.newFixedThreadPool(5);

        Runnable task = () -> {
            for (int i = 0; i < 100; i++) {
                System.out.println("task: " + i);
                try {
                    Thread.sleep(10000);
                } catch (InterruptedException e) {
                    throw new RuntimeException(e);
                }
            }
        };

        executor.execute(task);
        executor.shutdown();
        boolean termination = executor.awaitTermination(3, TimeUnit.SECONDS);
        if (!termination) executor.shutdownNow();
    }

    private static void m2() {
        var executors = Executors.newSingleThreadExecutor();

        Runnable task = () -> {
            System.out.println(Thread.currentThread() + "::" + new Date());
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        executors.execute(task);
        executors.execute(task);
        executors.execute(task);
        executors.execute(task);

        executors.shutdown();/// waits until all tasks finished then shut down thread pool and all threads
        executors.shutdownNow();/// immediately shuts down all threads and tries to close thread pool
    }

    private static void m1() {
        ScheduledExecutorService service = Executors.newScheduledThreadPool(5);

        Runnable task = () -> {
            System.out.println(Thread.currentThread() + "::" + new Date());
            try {
                Thread.sleep(4000);
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
        };

        service.scheduleAtFixedRate(task, 1, 5, TimeUnit.SECONDS); /// doesn't wait until task is done
        service.scheduleWithFixedDelay(task, 1, 1, TimeUnit.SECONDS);/// vise versa waits until the task is done
        service.schedule(task, 1, TimeUnit.SECONDS);/// waits delay and works only one time

        service.shutdown();
    }
}
