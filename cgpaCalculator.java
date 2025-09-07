package Begining;
import java.util.Scanner;

public class cgpaCalculator {

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        DataBase db = new DataBase();
        db.start();
        Semester sem = new Semester();
        // Example: System.out.println(sem.gpaList.get(0)); if exposed

        input.close(); // Optional, but good if input isn't reused
    }
}
