package sunbeam;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class A5Q2 {

    public static void countWords(String text) {
        text = text.toLowerCase();
        text = text.replaceAll("[^a-zA-Z0-9 ]", "");

        String[] words = text.split("\\s+");
        HashMap<String, Integer> map = new HashMap<>();

        for (String word : words) {
            if (!word.isEmpty()) {
                map.put(word, map.getOrDefault(word, 0) + 1);
            }
        }

        System.out.println("Word occurrences:");
        for (Map.Entry<String, Integer> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("Choose input method:");
        System.out.println("1. Enter a line");
        System.out.println("2. Read from file");
        int choice = sc.nextInt();
        sc.nextLine();

        if (choice == 1) {
            System.out.println("Enter a line:");
            String line = sc.nextLine();
            countWords(line);

        } else if (choice == 2) {
            System.out.print("Enter file name: ");
            String fileName = sc.nextLine();

            StringBuilder content = new StringBuilder();

            try {
                BufferedReader br = new BufferedReader(new FileReader(fileName));
                String line;

                while ((line = br.readLine()) != null) {
                    content.append(line).append(" ");
                }

                br.close();
                countWords(content.toString());

            } catch (IOException e) {
                System.out.println("Error reading file.");
            }

        } else {
            System.out.println("Invalid choice.");
        }

        sc.close();
    }
}