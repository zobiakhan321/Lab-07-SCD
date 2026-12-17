
class StopDemo extends Thread {

    private volatile boolean running = true;

    public void run() {

        while (running) {
            System.out.println("Thread is running...");

            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                break;
            }
        }

        System.out.println("Thread stopped safely!");
    }

    public void stopThread() {
        running = false;
    }

    public static void main(String[] args)
            throws InterruptedException {

        StopDemo t = new StopDemo();

        t.start();

        Thread.sleep(3000);

        t.stopThread();

        t.join();
    }
}
