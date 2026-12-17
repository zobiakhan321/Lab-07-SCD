import java.io.FileWriter;
import java.io.IOException;
class FileLogger {

    public synchronized void writeLog(String message) {
        try {
            FileWriter writer =
                new FileWriter("thread_log.txt", true);

            writer.write(message + "\n");
            writer.close();
            System.out.println(message);
        } catch (IOException e) {
            System.out.println("Error writing file");
        }
    }
}
public class LoggingDemo {
    public static void main(String[] args) {

        FileLogger logger = new FileLogger();

        Thread t1 = new Thread(() -> {

            logger.writeLog("Thread 1 started");
            logger.writeLog("Thread 1 is working");
            logger.writeLog("Thread 1 stopped");
        });
        Thread t2 = new Thread(() -> {

            logger.writeLog("Thread 2 started");
            logger.writeLog("Thread 2 is working");
            logger.writeLog("Thread 2 stopped");
        });
        t1.start();
        t2.start();
    }
}
