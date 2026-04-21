package sunbeam;

public class CircularLinkedList {

    static class Employee {
        int empId;
        String name;
        double salary;
        Employee next;

        Employee(int id, String name, double salary) {
            this.empId = id;
            this.name = name;
            this.salary = salary;
        }
    }

    private Employee tail;

    public boolean isEmpty() {
        return tail == null;
    }

    public void addEmployee(int id, String name, double salary) {
        Employee newnode = new Employee(id, name, salary);

        if (tail == null) {
            tail = newnode;
            newnode.next = newnode;
        } else {
            newnode.next = tail.next;
            tail.next = newnode;
            tail = newnode;
        }
    }

    public void display() {
        if (tail == null) {
            System.out.println("List is empty");
            return;
        }

        Employee head = tail.next;
        Employee trav = head;

        do {
            System.out.println(trav.empId + " | " + trav.name + " | " + trav.salary);
            trav = trav.next;
        } while (trav != head);
    }

    public void searchByName(String name) {
        if (tail == null) return;

        Employee head = tail.next;
        Employee trav = head;
        boolean found = false;

        do {
            if (trav.name.equalsIgnoreCase(name)) {
                System.out.println("Found: " + trav.empId + " | " + trav.name + " | " + trav.salary);
                found = true;
            }
            trav = trav.next;
        } while (trav != head);

        if (!found)
            System.out.println("Employee not found");
    }

    public void deleteById(int id) {
        if (tail == null) return;

        Employee head = tail.next;
        Employee trav = head;
        Employee prev = tail;

        do {
            if (trav.empId == id) {

                if (trav == tail && trav == tail.next) {
                    tail = null; // only one node
                } 
                else {
                    prev.next = trav.next;
                    if (trav == tail)
                        tail = prev;
                }

                System.out.println("Employee deleted");
                return;
            }

            prev = trav;
            trav = trav.next;

        } while (trav != head);

        System.out.println("Employee not found");
    }

    public void updateSalary(int id, double newSalary) {
        if (tail == null) return;

        Employee head = tail.next;
        Employee trav = head;

        do {
            if (trav.empId == id) {
                trav.salary = newSalary;
                System.out.println("Salary updated");
                return;
            }
            trav = trav.next;
        } while (trav != head);

        System.out.println("Employee not found");
    }

    public void sortBySalary() {
        if (tail == null) return;

        Employee head = tail.next;
        boolean swapped;

        do {
            swapped = false;
            Employee curr = head;

            do {
                Employee nextNode = curr.next;

                if (curr.salary > nextNode.salary) {
                    // swap data
                    int id = curr.empId;
                    String name = curr.name;
                    double sal = curr.salary;

                    curr.empId = nextNode.empId;
                    curr.name = nextNode.name;
                    curr.salary = nextNode.salary;

                    nextNode.empId = id;
                    nextNode.name = name;
                    nextNode.salary = sal;

                    swapped = true;
                }

                curr = curr.next;
            } while (curr.next != head);

        } while (swapped);

        System.out.println("Sorted by salary");
    }
}