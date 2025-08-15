package pack3;

import java.io.*;

public class ReverseFileContent {
    public static void main(String[] args) {
        String filePath = "example.txt"; // file in project folder

        try {
            File file = new File(filePath);

            // If file doesn't exist, create it with some default content
            if (!file.exists()) {
                try (FileWriter writer = new FileWriter(file)) {
                    writer.write("Hello World!");
                }
                System.out.println("example.txt created with sample text.");
            }

            // Read the content
            FileReader reader = new FileReader(file);
            StringBuilder content = new StringBuilder();
            int ch;
            while ((ch = reader.read()) != -1) {
                content.append((char) ch);
            }
            reader.close();

            // Reverse content
            content.reverse();

            // Write back to the same file
            FileWriter writer = new FileWriter(file);
            writer.write(content.toString());
            writer.close();

            System.out.println("File content reversed successfully!");
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

