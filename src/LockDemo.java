import java.util.concurrent.locks.ReentrantLock;

class SharedResource {
    ReentrantLock lock = new ReentrantLock();
    public void display(String name) {

        lock.lock();
        try {
            System.out.println(name + " is accessing resource");

            Thread.sleep(1000);

            System.out.println(name + " completed work");

        } catch (InterruptedException e) {

            Thread.currentThread().interrupt();

        } finally {
            lock.unlock();
        }
    }
}
public class LockDemo {
    public static void main(String[] args) {

        SharedResource resource = new SharedResource();

        Thread t1 = new Thread(() ->
            resource.display("Thread 1"));

        Thread t2 = new Thread(() ->
            resource.display("Thread 2"));

        t1.start();
        t2.start();
    }
}

