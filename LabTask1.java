class NumberPrinter extends Thread {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Number: " + i);
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

class SquarePrinter implements Runnable {
    @Override
    public void run() {
        for (int i = 1; i <= 10; i++) {
            System.out.println("Square of " + i + ": " + (i * i));
            try {
                Thread.sleep(50);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }
}

public class LabTask1 {
    public static void main(String[] args) throws InterruptedException {
        Thread numberThread = new NumberPrinter();
        Thread squareThread = new Thread(new SquarePrinter());

        numberThread.start();
        squareThread.start();

        numberThread.join();
        squareThread.join();
    }
}