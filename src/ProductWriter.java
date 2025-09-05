import java.io.*;
import java.util.*;

public class ProductWriter {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        boolean done = false;

        try {
            PrintWriter out = new PrintWriter(new FileWriter("ProductTestData.txt"));

            while (!done) {
                String id = SafeInput.getNonZeroLenString(in, "Enter product ID");
                String name = SafeInput.getNonZeroLenString(in, "Enter product name");
                String description = SafeInput.getNonZeroLenString(in, "Enter product description");
                double cost = SafeInput.getDouble(in, "Enter product cost");

                // Write to file in CSV format
                out.printf("%s, %s, %s, %.2f%n", id, name, description, cost);

                // Ask if user wants to add another product
                done = !SafeInput.getYNConfirm(in, "Add another product?");
            }

            out.close();
            System.out.println("ProductTestData.txt has been created.");
        } catch (IOException e) {
            System.out.println("Error writing to file: " + e.getMessage());
        }
    }
}
