import java.util.concurrent.CountDownLatch;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class CountDown {
    private static final Lock lock = new ReentrantLock();
    public static void main(String[] args) throws InterruptedException {
        CountDownLatch latch = new CountDownLatch(3);

        new Thread(() -> {
            System.out.println("task 1 is started");
            latch.countDown();
            System.out.println("task 1 is completed");
        }).start();

        new Thread(() -> {
            System.out.println("task 2 is started");
            latch.countDown();
            System.out.println("task 2 is completed");
        }).start();

        new Thread(() -> {
            System.out.println("task 3 is started");
            latch.countDown();
            System.out.println("task 3 is completed");
        }).start();

        latch.await();
        System.out.println("all task are completed");
    }
}
