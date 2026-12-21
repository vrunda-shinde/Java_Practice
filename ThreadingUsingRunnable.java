import java.util.Scanner;

// Runnable class to compute factorial
class FactorialRunnable implements Runnable {
    int num;
    int fact = 1;

    FactorialRunnable(int num) {
        this.num = num;
    }

    public void run() {
        try {
            for (int i = 1; i <= num; i++) {
                fact *= i;
                Thread.sleep(100);  // Simulate delay
            }
            System.out.println("Factorial of " + num + " is " + fact);
        } catch (InterruptedException e) {
            System.out.println("Runnable thread interrupted.");
        }
    }
}

public class ThreadingUsingRunnable {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter four numbers:");
        int x1 = sc.nextInt();
        int x2 = sc.nextInt();
        int x3 = sc.nextInt();
        int x4 = sc.nextInt();
        sc.close();

        // Create runnable instances
        FactorialRunnable r1 = new FactorialRunnable(x1);
        FactorialRunnable r2 = new FactorialRunnable(x2);
        FactorialRunnable r3 = new FactorialRunnable(x3);
        FactorialRunnable r4 = new FactorialRunnable(x4);

        // Wrap runnables in Thread objects
        Thread t1 = new Thread(r1);
        Thread t2 = new Thread(r2);
        Thread t3 = new Thread(r3);
        Thread t4 = new Thread(r4);

        t1.start();
        t2.start();
        t3.start();
        t4.start();

        try {
            t1.join();
            t2.join();
            t3.join();
            t4.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("All threads have completed execution.");
    }
}
