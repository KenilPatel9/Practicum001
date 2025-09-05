import javax.swing.*;
import java.io.*;
import java.util.*;

public class ProductReader {
    public static void main(String[] args) {
        JFileChooser chooser = new JFileChooser();
        Scanner inFile = null;

        try {
            if (chooser.showOpenDialog(null) == JFileChooser.APPROVE_OPTION) {
                File selectedFile = chooser.getSelectedFile();
                inFile = new Scanner(new FileReader(selectedFile));

                // Print header
                System.out.printf("%-8s %-15s %-30s %-10s%n", "ID#", "Name", "Description", "Cost");
                System.out.println("============================================================================");

                // Read file line by line
                while (inFile.hasNextLine()) {
                    String line = inFile.nextLine().trim();
                    String[] parts = line.split(",\\s*");

                    if (parts.length == 4) {
                        String id = parts[0];
                        String name = parts[1];
                        String desc = parts[2];
                        String cost = parts[3];

                        System.out.printf("%-8s %-15s %-30s $%-10s%n", id, name, desc, cost);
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
