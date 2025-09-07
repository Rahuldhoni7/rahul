package Begining;
import java.util.*;

public class DataBase {
    List<Semester> semesterList = new ArrayList<>();

    void start() {
        Scanner input = new Scanner(System.in);
        System.out.print("Enter number of semesters: ");
        int n = input.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.println("\n--- Semester " + (i + 1) + " ---");
            System.out.println("NOTE: Enter grades only in capital letters");
            Semester sem = new Semester();
            sem.store(i);
            semesterList.add(sem);
        }

        // Compute CGPA if more than one semester
        if (n > 1) {
            double totalGpa = 0.0;
            int count = 0;

            for (Semester sem : semesterList) {
                // Assuming each Semester has one GPA (index 0)
                if (!sem.gpaList.isEmpty()) {
                    totalGpa += sem.gpaList.get(0);
                    count++;
                }
            }

            if (count > 0) {
                double cgpa = totalGpa / count;
                System.out.printf("\nCGPA after %d semesters: %.2f\n", count, cgpa);
            } else {
                System.out.println("No GPA data found for CGPA calculation.");
            }
        }

        // input.close();  
    }
}
