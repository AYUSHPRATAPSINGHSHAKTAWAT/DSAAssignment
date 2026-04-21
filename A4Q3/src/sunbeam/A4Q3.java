package sunbeam;

import java.util.Scanner;

public class A4Q3 {

    public static int findNthOccurrence(int[] arr, int key, int n) {
        int count = 0;

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                count++;
                if (count == n) {
                    return i;
                }
            }
        }

        return -1; 
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter size of array: ");
        int size = sc.nextInt();

        int[] arr = new int[size];

        System.out.println("Enter array elements:");
        for (int i = 0; i < size; i++) {
            arr[i] = sc.nextInt();
        }

        System.out.print("Enter element to search: ");
        int key = sc.nextInt();

        System.out.print("Enter n (occurrence number): ");
        int n = sc.nextInt();

        int result = findNthOccurrence(arr, key, n);

        if (result != -1) {
            System.out.println("Nth occurrence found at index: " + result);
        } else {
            System.out.println("Nth occurrence not found. Output: -1");
        }

        sc.close();
    }
}

