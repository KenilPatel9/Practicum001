import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;
import java.util.ArrayList;
import java.util.Scanner;

public class PersonGenerator
{
    public static void main(String[] args)
    {
        ArrayList<String> folks = new ArrayList<>();
        Scanner in = new Scanner(System.in);

        boolean done = false;

        /*
        a.	ID (a String)
        b.	FirstName
        c.	LastName
        d.	Title (a string like Mr., Mrs., Ms., Dr., etc.)
        e.	YearOfBirth (an int)
        */
String personRec = "";
String ID = "";
String firstName = "";
String lastName = "";
String title = "";
int YOB = 0;

do {
    ID = SafeInput.getNonZeroLenString(in, "Enter the ID [6 digits] ");
    firstName = SafeInput.getNonZeroLenString(in, "Enter the ID First Name: ");
    lastName= SafeInput.getNonZeroLenString(in, "Enter the Last Name: ");
    title= SafeInput.getNonZeroLenString(in, "Enter the title: ");
    YOB = SafeInput.getRangedInt(in, "Enter the year of Birth: ", 1000, 9999);

    personRec = ID + ", " + firstName + ", " + lastName + ", " + title + ", " + YOB;
    folks.add(personRec);

    done = SafeInput.getYNConfirm(in, "Are you done?" );

    try {
        PrintWriter out = new PrintWriter(new FileWriter("PersonTestData.txt", true));
        out.println(ID + ", " + firstName + ", " + lastName + ", " + title + ", " + YOB);
        out.close();
    } catch (IOException e) {
        System.out.println("Error writing to file: " + e.getMessage());
    }

}while(!done);

for( String p: folks)
    System.out.println(p);

    }
}
