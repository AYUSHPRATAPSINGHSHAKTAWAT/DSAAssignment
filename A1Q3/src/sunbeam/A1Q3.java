package sunbeam;

import java.util.Scanner;

public class A1Q3 {

	public static void main(String[] args) {
		Scanner sc  = new Scanner(System.in);
		LinkedList list = new LinkedList();
		
		System.out.println("Enter no. values to be added in linked list :");
		int num = sc.nextInt();
		
		for(int i=0; i<num; i++) {
			System.out.println("Enter node "+(i+1)+" value :");
			int value = sc.nextInt();
			list.addElement(value);
			list.display();
		}
		
		list.display();
		sc.close();
	}
}
