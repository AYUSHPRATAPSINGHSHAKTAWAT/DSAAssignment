package sunbeam;


public class LinkedList {

    static class Node {
        int data;
        Node next;
        Node(int v) { data = v; }
    }

    private Node tail;

    public boolean isEmpty() {
        return tail == null;
    }

    public void addFirst(int value) {
        Node newnode = new Node(value);

        if (tail == null) {
            tail = newnode;
            newnode.next = newnode;
        } else {
            newnode.next = tail.next;
            tail.next = newnode; 
        }
    }

   
    public void deleteFirst() {
        if (tail == null) return;

        if (tail.next == tail) {
            tail = null;
        } else {
            tail.next = tail.next.next;
        }
    }

    public void deleteLast() {
        if (tail == null) return;

        if (tail.next == tail) {
            tail = null;
            return;
        }

        Node trav = tail.next;
        while (trav.next != tail) {
            trav = trav.next;
        }

        trav.next = tail.next;
        tail = trav;
    }

    public void addPosition(int data, int pos) {
        if (pos == 0) {
            addFirst(data);
            return;
        }

        if (tail == null) return;

        Node newNode = new Node(data);
        Node head = tail.next;
        Node trav = head;

        for (int i = 0; i < pos - 1 && trav.next != head; i++) {
            trav = trav.next;
        }

        newNode.next = trav.next;
        trav.next = newNode;

        if (trav == tail) {
            tail = newNode;
        }
    }
    
    public void deletePosition(int pos) {
        if (tail == null) return;

        if (pos == 0) {
            deleteFirst();
            return;
        }

        Node head = tail.next;
        Node trav = head;

        for (int i = 0; i < pos - 1; i++) {
            trav = trav.next;
            if (trav.next == head) {
                System.out.println("Invalid Position");
                return;
            }
        }

        Node target = trav.next;

        if (target == tail) {
            deleteLast();
        } else {
            trav.next = target.next;
        }
    }

    public void display() {
        if (tail == null) return;

        Node head = tail.next;
        Node trav = head;

        System.out.print("List: ");
        do {
            System.out.print(trav.data + " ");
            trav = trav.next;
        } while (trav != head);

        System.out.println();
    }
}