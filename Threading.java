import java.util.*;

class Factorial extends Thread {
    int num;
    int fact = 1;

    Factorial(int num) {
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
            System.out.println("Thread " + this.getName() + " interrupted.");
        }
    }
}

class Factorial1 implements Runnable {
    int num;
    int fact = 1;

    Factorial1(int num) {
        this.num = num;
    }

    public void run() {
        try {
            Thread.yield();  // Suggests to give up CPU if other threads are waiting
            for (int i = 1; i <= num; i++) {
                fact *= i;
                Thread.sleep(80);  // Simulate delay
            }
            System.out.println("Factorial of " + num + " is " + fact);
        } catch (InterruptedException e) {
            System.out.println("Runnable thread interrupted.");
        }
    }
}

public class Threading {
    public static void main(String args[]) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter First number:");
        int x1 = sc.nextInt();
        System.out.println("Enter Second number:");
        int x2 = sc.nextInt();
        System.out.println("Enter Third number:");
        int x3 = sc.nextInt();
        System.out.println("Enter Fourth number:");
        int x4 = sc.nextInt();

        Factorial f1 = new Factorial(x1);
        Factorial f2 = new Factorial(x2);
        Factorial1 f3 = new Factorial1(x3);
        Factorial f4 = new Factorial(x4);

        Thread t1 = new Thread(f3);
        Thread t2 = new Thread(f4);

        f1.start();
        f2.start();
        t1.start();
        t2.start();

        try {
            f1.join();  // Main thread waits for f1
            f2.join();  // Main thread waits for f2
            t1.join();  // Main thread waits for t1
            t2.join();  // Main thread waits for t2
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("All threads have completed execution.");
    }
}
