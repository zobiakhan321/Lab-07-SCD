
class CalculationThread extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Calculation: " + (i * 10));

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                System.out.println("Calculation interrupted");
                return;
            }
        }
    }
}

class LoggingThread extends Thread {

    public void run() {

        for (int i = 1; i <= 5; i++) {

            System.out.println("Logging Data: " + i);

            try {
                Thread.sleep(1500);
            } catch (InterruptedException e) {
                System.out.println("Logging interrupted");
                return;
            }
        }
    }
}

public class ThreadDemo {

    public static void main(String[] args) {

        CalculationThread t1 = new CalculationThread();
        LoggingThread t2 = new LoggingThread();

        // Start both threads
        t1.start();
        t2.start();

        try {

            // Wait for calculation thread to finish
            t1.join();

            System.out.println("Calculation completed!");

            // Wait for logging thread to finish
            t2.join();

        } catch (InterruptedException e) {
            System.out.println(e);
        }

        System.out.println("All tasks completed!");
    }
}
