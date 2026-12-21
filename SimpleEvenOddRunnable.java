import java.util.Scanner;

// Runnable to print even numbers
class EvenRunnable implements Runnable {
    int limit;

    EvenRunnable(int limit) {
        this.limit = limit;
    }

    public void run() {
        for (int i = 0; i <= limit; i++) {
            if (i % 2 == 0) {
                System.out.println("Even: " + i);
            }
        }
    }
}

// Runnable to print odd numbers
class OddRunnable implements Runnable {
    int limit;

    OddRunnable(int limit) {
        this.limit = limit;
    }

    public void run() {
        for (int i = 0; i <= limit; i++) {
            if (i % 2 != 0) {
                System.out.println("Odd: " + i);
            }
        }
    }
}

// Main class
public class SimpleEvenOddRunnable {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the limit: ");
        int limit = scanner.nextInt();
        scanner.close();

        Thread evenThread = new Thread(new EvenRunnable(limit));
        Thread oddThread = new Thread(new OddRunnable(limit));

        evenThread.start();
        oddThread.start();
    }
}
