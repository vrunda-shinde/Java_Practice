import java.util.Scanner;

// Thread to print even numbers
class EvenThread extends Thread {
    int limit;

    EvenThread(int limit) {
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

// Thread to print odd numbers
class OddThread extends Thread {
    int limit;

    OddThread(int limit) {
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
public class SimpleEvenOdd1 {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter the limit: ");
        int limit = scanner.nextInt();

        EvenThread evenThread = new EvenThread(limit);
        OddThread oddThread = new OddThread(limit);

        evenThread.start();
        oddThread.start();
    }
}
