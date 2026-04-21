package com.sunbeam;

import java.util.Scanner;

public class Palindrom {
	
	public static boolean checkNum(int x) {
		int org=x, rev=0;
		 while(x!=0) {			 
			 rev = rev *10+x%10;
			 x=x/10;
		 }
		return org == rev;
		
	}

	public static boolean checkString(String str) {
		String revStr = "";
		
		for (int i=str.length()-1; i>=0; i--) {
			revStr =revStr +Character.toString(str.charAt(i));
		}

		if (str.equals(revStr)) {
			return true;
		} else {
			return false;
		}
	}
	
	public static boolean checkArray(int[] arr) {
	    int n = arr.length;

	    for (int i = 0; i < n / 2; i++) {
	        if (arr[i] != arr[n - 1 - i]) {
	            return false;
	        }
	    }
	    return true;
	}

	
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Enter the number to check palindrome :");
		int pal = sc.nextInt();
		
		boolean isPal = checkNum(pal);
		if(isPal) {
			System.out.println("Given number is palindrome.");
		} else {
			System.out.println("Given number is not a palindrome.");
		}
		
		System.out.println("\nEnter the string to check palindrome :");
		String str = sc.next();
		
		boolean isStrPal = checkString(str);
		if(isStrPal) {
			System.out.println("Given string is palindrome.");
		} else {
			System.out.println("Given string is not a palindrome.");
		}
		
		
		System.out.println("Enter array elements separated by space:");
        String input = sc.next();   // "1 2 3 2 1"

        String[] parts = input.split(" ");
        int[] arr = new int[parts.length];

        for (int i = 0; i < parts.length; i++) {
            arr[i] = Integer.parseInt(parts[i]);
        }

        
		boolean isArrPal = checkArray(arr);
		if(isArrPal) {
			System.out.println("Given array is palindrome.");
		} else {
			System.out.println("Given array is not a palindrome.");
		}
	}

}
