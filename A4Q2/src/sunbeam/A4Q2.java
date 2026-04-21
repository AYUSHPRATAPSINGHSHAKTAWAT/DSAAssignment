package sunbeam;

import java.util.Scanner;

public class A4Q2 {

    public static int fibonacci(int n) {
        if (n == 0)
            return 0;
        if (n == 1)
            return 1;

        return fibonacci(n - 1) + fibonacci(n - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        if (n < 0) {
            System.out.println("Enter a non-negative number.");
        } else {
            System.out.println("Fibonacci of " + n + " is: " + fibonacci(n));
        }

        sc.close();
    }
}