package sunbeam;

import java.util.Scanner;

public class A2Q2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        CircularLinkedList list = new CircularLinkedList();
        int choice;

        do {
            System.out.println("\n1. Add Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Search by Name");
            System.out.println("4. Delete by ID");
            System.out.println("5. Update Salary");
            System.out.println("6. Sort by Salary");
            System.out.println("0. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();
                    System.out.print("Enter Salary: ");
                    double sal = sc.nextDouble();
                    list.addEmployee(id, name, sal);
                    break;

                case 2:
                    list.display();
                    break;

                case 3:
                    sc.nextLine();
                    System.out.print("Enter Name: ");
                    list.searchByName(sc.nextLine());
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    list.deleteById(sc.nextInt());
                    break;

                case 5:
                    System.out.print("Enter ID: ");
                    int uid = sc.nextInt();
                    System.out.print("Enter New Salary: ");
                    double ns = sc.nextDouble();
                    list.updateSalary(uid, ns);
                    break;

                case 6:
                    list.sortBySalary();
                    break;
            }

        } while (choice != 0);

        sc.close();
    }
}
