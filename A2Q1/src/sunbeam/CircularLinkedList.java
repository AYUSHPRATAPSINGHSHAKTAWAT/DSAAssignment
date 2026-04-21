package sunbeam;

public class CircularLinkedList {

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

    public void addLast(int value) {
        Node newnode = new Node(value);

        if (tail == null) {
            tail = newnode;
            newnode.next = newnode;
        } else {
            newnode.next = tail.next;
            tail.next = newnode;
            tail = newnode;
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