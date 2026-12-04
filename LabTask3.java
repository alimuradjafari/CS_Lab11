import java.util.List;
import java.util.concurrent.CopyOnWriteArrayList;

public class LabTask3 {
    public static void main(String[] args) throws InterruptedException {
        List<String> sharedList = new CopyOnWriteArrayList<>();

        Runnable writerTask = () -> {
            String threadName = Thread.currentThread().getName();
            for (int i = 1; i <= 5; i++) {
                String entry = threadName + "-Item-" + i;
                sharedList.add(entry);
                System.out.println("[Write] Added " + entry);
                try {
                    Thread.sleep(30);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Runnable readerTask = () -> {
            String threadName = Thread.currentThread().getName();
            for (int i = 0; i < 5; i++) {
                System.out.println("[Read by " + threadName + "] Current size: " + sharedList.size() + " -> " + sharedList);
                try {
                    Thread.sleep(40);
                } catch (InterruptedException e) {
                    Thread.currentThread().interrupt();
                }
            }
        };

        Thread writer1 = new Thread(writerTask, "Writer-1");
        Thread writer2 = new Thread(writerTask, "Writer-2");
        Thread reader1 = new Thread(readerTask, "Reader-1");
        Thread reader2 = new Thread(readerTask, "Reader-2");

        writer1.start();
        writer2.start();
        reader1.start();
        reader2.start();

        writer1.join();
        writer2.join();
        reader1.join();
        reader2.join();

        System.out.println("Final List (" + sharedList.size() + " elements): " + sharedList);
    }
}