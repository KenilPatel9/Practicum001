import javax.swing.*;
import java.io.*;
import java.util.*;

public class PersonReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        Scanner inFile = null;

        try {
            // Step 1: Let the user pick the file
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                inFile = new Scanner(new FileReader(selectedFile));

                // Step 2: Print table header
                System.out.printf("%-8s %-12s %-12s %-8s %-6s%n",
                        "ID#", "Firstname", "Lastname", "Title", "YOB");
                System.out.println("==========================================================");

                // Step 3: Read and format each line
                while (inFile.hasNextLine()) {
                    String line = inFile.nextLine().trim();
                    String[] parts = line.split(",\\s*"); // handles comma or comma+space

                    if (parts.length == 5) {
                        String id = parts[0];
                        String first = parts[1];
                        String last = parts[2];
                        String title = parts[3];
                        String yob = parts[4];

                        // Print formatted row using String.format
                        System.out.printf("%-8s %-12s %-12s %-8s %-6s%n",
                                id, first, last, title, yob);
                    }
                }
            }
        } catch (IOException e) {
            System.out.println("Error reading file: " + e.getMessage());
        } finally {
            if (inFile != null) inFile.close();
        }
    }
}
