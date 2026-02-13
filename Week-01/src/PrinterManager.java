import java.util.Queue;
import java.util.LinkedList;

public class PrinterManager {
    private static PrinterManager instance;
    private static final Object lock = new Object();

    private final Queue<String> printQueue = new LinkedList<>();

    private PrinterManager() {

        // Inicialicer conection printer
    }

    public static PrinterManager getInstance() {
        synchronized (lock) {
            if (instance == null) {
                instance = new PrinterManager();
            }
            return instance;
        }
    }

    public void addToQueue(String document) {
        printQueue.add(document);

    }
    public String printNext() {
        return printQueue.poll();
    }
}


