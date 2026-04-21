package sunbeam;

import java.util.Scanner;

public class A4Q4 {

    public static int findLastOccurrence(int[] arr, int key) {
        int index = -1; 

        for (int i = 0; i < arr.length; i++) {
            if (arr[i] == key) {
                index = i; 
            }
        }

        return index;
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

        System.out.print("Enter key to search: ");
        int key = sc.nextInt();

        int result = findLastOccurrence(arr, key);

        if (result != -1) {
            System.out.println("Last occurrence found at index: " + result);
        } else {
            System.out.println("Key not found. Output: -1");
        }

        sc.close();
    }
}