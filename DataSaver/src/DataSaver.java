import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class DataSaver {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        ArrayList<String> records = new ArrayList<>();
        int idCounter = 1;
        boolean moreData;

        System.out.println("== Data Saver ==");

        do {
            System.out.println("Enter First Name: ");
            String firstName = in.nextLine().trim();

            System.out.println("Enter Last Name: ");
            String lastName = in.nextLine().trim();

            String id = String.format("%06d", idCounter++);

            System.out.println("Enter Email: ");
            String email = in.nextLine().trim();

            System.out.println("Enter Birth Year: ");
            int year = Integer.parseInt(in.nextLine().trim());

            String record = String.format("%s, %s, %s, %s, %d", firstName, lastName, id, email, year);
            records.add(record);

            System.out.println("Do you want to add another record? [Y/N]: ");
            String response = in.nextLine().trim().toLowerCase();
            moreData = response.equalsIgnoreCase("y");

        } while (moreData);

        System.out.println("\nEnter the file name to save (without extension): ");
        String fileName = in.nextLine().trim() + ".csv";

        Path file = Paths.get("src", fileName);

        try {
            Files.write(file, records);
            System.out.println("\nFile saved successfully at: " + file.toAbsolutePath());
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}