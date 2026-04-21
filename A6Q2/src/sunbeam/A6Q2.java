package sunbeam;

import java.util.Scanner;

class Node {
    int data;
    Node left, right;

    Node(int data) {
        this.data = data;
        left = right = null;
    }
}

public class A6Q2 {

    static Node insert(Node root, int data) {
        if (root == null) return new Node(data);

        if (data < root.data)
            root.left = insert(root.left, data);
        else if (data > root.data)
            root.right = insert(root.right, data);

        return root;
    }

    static Node find(Node root, int key) {
        while (root != null) {
            if (key == root.data) return root;
            else if (key < root.data) root = root.left;
            else root = root.right;
        }
        return null;
    }

    static Node findMin(Node root) {
        while (root.left != null)
            root = root.left;
        return root;
    }

    static Node inorderSuccessor(Node root, int key) {
        Node current = find(root, key);
        if (current == null) return null;

        if (current.right != null)
            return findMin(current.right);

        Node successor = null;
        Node ancestor = root;

        while (ancestor != current) {
            if (key < ancestor.data) {
                successor = ancestor;
                ancestor = ancestor.left;
            } else {
                ancestor = ancestor.right;
            }
        }

        return successor;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        Node root = null;

        System.out.println("Enter node values:");
        for (int i = 0; i < n; i++) {
            root = insert(root, sc.nextInt());
        }

        System.out.print("Enter node to find successor: ");
        int key = sc.nextInt();

        Node succ = inorderSuccessor(root, key);

        if (succ != null)
            System.out.println("Inorder Successor of " + key + " is: " + succ.data);
        else
            System.out.println("No inorder successor exists");

        sc.close();
    }
}
