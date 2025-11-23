package threading;
public class DatabaseLogger extends Thread {

    private static int logCount = 0;

    @Override
    public synchronized void run() {
        logCount++;
        System.out.println("Database operation logged. Entry #: " + logCount);
    }
}
