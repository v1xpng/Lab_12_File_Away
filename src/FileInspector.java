import javax.swing.*;
import java.io.*;
import java.nio.file.*;
import java.util.List;



public class FileInspector {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser(new File("src")); // start in src folder
        int result = chooser.showOpenDialog(null);

        if (result == JFileChooser.APPROVE_OPTION) {
            File selectedFile = chooser.getSelectedFile();
            Path filePath = selectedFile.toPath();

            int lineCount = 0;
            int wordCount = 0;
            int charCount = 0;

            System.out.println("\nReading file: " + selectedFile.getName());
            System.out.println("=========================================\n");

            try {
                List<String> lines = Files.readAllLines(filePath);

                for (String line : lines) {
                    System.out.println(line); // echo to screen
                    lineCount++;
                    String[] words = line.trim().split("\\s+");
                    if (!line.trim().isEmpty()) {
                        wordCount += words.length;
                    }
                    charCount += line.length();
                }

                System.out.println("\n== File Summary ==");
                System.out.println("File Name: " + selectedFile.getName());
                System.out.println("Number of Lines: " + lineCount);
                System.out.println("Number of Words: " + wordCount);
                System.out.println("Number of Characters: " + charCount);

            } catch (IOException e) {
                System.out.println("Error reading file: " + e.getMessage());
            }
        } else {
            System.out.println("File selection cancelled.");
        }
    }
}