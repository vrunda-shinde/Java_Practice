import java.util.Scanner;

// Thread class to compute factorial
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

public class ThreadingUsingExtends {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Enter four numbers:");
        int x1 = sc.nextInt();
        int x2 = sc.nextInt();
        int x3 = sc.nextInt();
        int x4 = sc.nextInt();
        sc.close();

        // Create and start threads
        Factorial f1 = new Factorial(x1);
        Factorial f2 = new Factorial(x2);
        Factorial f3 = new Factorial(x3);
        Factorial f4 = new Factorial(x4);

        f1.start();
        f2.start();
        f3.start();
        f4.start();

        try {
            f1.join();
            f2.join();
            f3.join();
            f4.join();
        } catch (InterruptedException e) {
            System.out.println("Main thread interrupted.");
        }

        System.out.println("All threads have completed execution.");
    }
}
