package com.sunbeam;

import java.util.Scanner;

public class A1Q2 {
	
	public static void main(String[] args) {
			Scanner sc  = new Scanner(System.in);
			LinkedList list = new LinkedList();
			
			System.out.println("Enter no. values to be added in linked list :");
			int num = sc.nextInt();
			
			for(int i=0; i<num; i++) {
				System.out.println("Enter node "+(i+1)+" value :");
				int value = sc.nextInt();
				list.addLast(value);
			}
			
//			list.display();
			
			System.out.println("1. Add before  :\n2. Add after  :\nEnter choice :");
			int ch = sc.nextInt();
			
			System.out.println("Enter value from which to add before or after :");
			int val = sc.nextInt();
			
			System.out.println("Enter value to add :");
			int addVal = sc.nextInt();
			
			switch(ch) {
				case 1:
					list.addBefore(addVal, val);
					break;
				case 2:
					list.addAfter(addVal,val);
					break;
			}
			
			list.display();
			sc.close();
	}
}

	

