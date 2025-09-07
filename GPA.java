package Begining;
import java.util.*;

public class GPA {
    private final Map<String, Integer> gradepoints = new HashMap<>();
    private int sumAndMultiples = 0;
    private int sumOfCredits = 0;

    public GPA() {
        List<String> valid = Arrays.asList("O", "A+", "A", "B+", "B", "C", "D", "U");
        int pts = 10;
        for (String grade : valid) {
            if (grade.equals("U")) {
                gradepoints.put(grade, 0);
            } else {
                gradepoints.put(grade, pts--);
            }
        }
    }

    public void calculate(String grade, int credits) {
        if ("U".equals(grade)) {
            return;
        }
        sumAndMultiples += gradepoints.get(grade) * credits;
        sumOfCredits += credits;
    }


    public double get() {
        if (sumOfCredits == 0) 
        	return 0.0;
        return (double) sumAndMultiples / sumOfCredits;
    }
}


