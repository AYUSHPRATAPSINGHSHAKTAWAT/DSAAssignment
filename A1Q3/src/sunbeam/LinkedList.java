package sunbeam;

public class LinkedList{
	public static class Node{
		private int data;
		private Node next;
		
		public Node(int value) {
			this.data=value;
			this.next =null;
		}
	}
	
	private Node head;
	public LinkedList() {
		head = null;
	}
	public boolean isEmpty() {
		return head == null;
	}
	
	public void addElement(int value) {
	    Node newnode = new Node(value);

	    if (head == null || head.data >= value) {
	        newnode.next = head;
	        head = newnode;
	        return;
	    }

	    Node trav = head;

	    while (trav.next != null && trav.next.data < value) {
	        trav = trav.next;
	    }
	    newnode.next = trav.next;
	    trav.next = newnode;
	}
	
	public void display() {
		Node trav = head;
		System.out.println("Sorted Linked List :");
		
		while(trav != null) {
			System.out.println(" "+ trav.data);
			trav = trav.next;
		}
	}
}
