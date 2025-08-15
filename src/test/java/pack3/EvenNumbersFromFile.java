package pack3;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.util.Scanner;

public class EvenNumbersFromFile {
    public static void main(String[] args) {
        String fileName = "numbers.txt";

        try {
            // Step 1: Create the file with numbers 0 to 10
            FileWriter writer = new FileWriter(fileName);
            for (int i = 0; i <= 10; i++) {
                writer.write(i + (i < 10 ? "," : "")); // add comma except after last number
            }
            writer.close();
            System.out.println("numbers.txt created.");

            // Step 2: Read the file using Scanner
            File file = new File(fileName);
            Scanner scanner = new Scanner(file);

            // Use comma as delimiter
            scanner.useDelimiter(",");

            System.out.println("Even numbers in file:");
            while (scanner.hasNext()) {
                int num = scanner.nextInt();
                if (num % 2 == 0) { // check even
                    System.out.print(num + " ");
                }
            }
            scanner.close();

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

