package sunbeam;

public class Program {

	public static void main(String[] args) {
		
		LinkedList l1 = new LinkedList();
		
		l1.addFirst(40);
		l1.addFirst(30);
		l1.addFirst(20);
		l1.addFirst(10);
		
		l1.addPosition(60,3);
		l1.deletePosition(4);
	
		l1.display();
	}
}




