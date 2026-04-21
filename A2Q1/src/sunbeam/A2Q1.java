package sunbeam;

public class A2Q1 {

	public static void main(String[] args) {
		CircularLinkedList l1 = new CircularLinkedList();
		
		l1.addFirst(40);
		l1.addFirst(30);
		l1.addFirst(20);
		l1.addFirst(10);
		
		l1.addLast(50);
		l1.addPosition(60,2);

		
		l1.deleteFirst();
		l1.deletePosition(3);
		l1.deleteLast();
		
		l1.display();

	}
}
