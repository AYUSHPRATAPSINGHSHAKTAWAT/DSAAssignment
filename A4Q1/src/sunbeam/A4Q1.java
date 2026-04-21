package sunbeam;

import java.util.Scanner;

public class A4Q1 {

    public static void printBinary(int n) {
        if (n == 0) {
            return;
        }

        printBinary(n / 2);
        System.out.print(n % 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a decimal number: ");
        int number = sc.nextInt();

        if (number == 0) {
            System.out.print(0);
        } else if (number > 0) {
            printBinary(number);
        }

        sc.close();
    }
}