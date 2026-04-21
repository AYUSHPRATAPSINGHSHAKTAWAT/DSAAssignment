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

public class A6Q1 {

    public static Node insert(Node root, int data) {
        if (root == null) {
            return new Node(data);
        }

        if (data < root.data) {
            root.left = insert(root.left, data);
        } else if (data > root.data) {
            root.right = insert(root.right, data);
        }

        return root;
    }

    public static int findLevel(Node root, int key) {
        int level = 1;

        while (root != null) {
            if (key == root.data) {
                return level;
            } else if (key < root.data) {
                root = root.left;
            } else {
                root = root.right;
            }
            level++;
        }

        return -1;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of nodes: ");
        int n = sc.nextInt();

        Node root = null;

        System.out.println("Enter node values:");
        for (int i = 0; i < n; i++) {
            int val = sc.nextInt();
            root = insert(root, val);
        }

        System.out.print("Enter value to find level: ");
        int key = sc.nextInt();

        int level = findLevel(root, key);

        if (level != -1) {
            System.out.println("Level of node " + key + " is: " + level);
        } else {
            System.out.println("Node not found in BST");
        }

        sc.close();
    }
}