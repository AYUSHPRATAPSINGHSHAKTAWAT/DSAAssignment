package com.sunbeam;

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
	
	
	public void addLast(int value){
		Node newnode = new  Node(value);
		if(head == null)
			head = newnode;
		else {
			Node trav = head;
			while(trav.next != null)
				trav = trav.next;
			trav.next = newnode;
		}
	}
	public void addBefore(int value, int rval) {
		Node newnode = new Node(value);
		Node trav = head;
		
		if (trav.data == rval) {
			newnode.next = head;
			head = newnode;
		} else {
			
			while (trav.next != null && trav.next.data != rval) {
		        trav = trav.next;
		    }

		    if (trav.next == null) {
		        System.out.println("Value not found");
		        return;
		    }

		    newnode.next = trav.next;
		    trav.next = newnode;
		}
	}
	
	public void addAfter(int value, int rval) {
		Node newnode = new Node(value);
		Node trav = head;
		
		while(trav.data != rval) {
			trav = trav.next; 
		}	
		
		if(trav.next == null) {
			newnode.next = null;
			trav.next = newnode;
		} else {
			newnode.next = trav.next;
			trav.next = newnode;
		}
	}
	
	
	public void display() {
		Node trav = head;
		System.out.println("Linked List :");
		
		while(trav != null) {
			System.out.println(" "+ trav.data);
			trav = trav.next;
		}
	}
}
