import java.util.ArrayList;
import java.util.List;

public class Grades {
    private ArrayList<Integer> grades;

    public Grades() {
        this.grades = new ArrayList<>();
    }

    public void addGrade(int addGrade) {
        if (addGrade >= 0 && addGrade <= 100) {
            grades.add(addGrade);
        }
    }

    public String avgGrade(List<Integer> grades) {
        double avg = 0;
        int sum = 0;

        for (int g : grades) {
            sum += g;
        }

        avg = 1.0 * sum / grades.size();
        return String.valueOf(avg);
    }

    public String avgGradePass() {
        List<Integer> passingGrades = new ArrayList<>();
        for (int g : this.grades) {
            if (g > 49) {
                passingGrades.add(g);
            }
        }

        if (passingGrades.isEmpty()) {
            return "-";
        }
        return avgGrade(passingGrades); 
    }

    public String passPercentage() {
        List<Integer> passingGrades = new ArrayList<>();

        for (int g : this.grades) {
            if (g > 49) {
                passingGrades.add(g);
            }
        }

        double result = 0;
        if (!passingGrades.isEmpty()) {
            result = 100.0 * passingGrades.size() / this.grades.size();
        } else {
            result = 0.0;
        }

        return String.valueOf(result);
    }

    public void gradeDistribution() {
        int[] gradeDistribution = new int[6]; 

        for (int g : this.grades) {
            if (g >= 90) {
                gradeDistribution[0]++;
            } else if (g >= 80) {
                gradeDistribution[1]++;
            } else if (g >= 70) {
                gradeDistribution[2]++;
            } else if (g >= 60) {
                gradeDistribution[3]++;
            } else if (g >= 50) {
                gradeDistribution[4]++;
            } else {
                gradeDistribution[5]++;
            }
        }

        System.out.println("Grade distribution:");
        int gradDistIndex = 5;
        for (int g : gradeDistribution) {
            System.out.print(gradDistIndex + ":");
            for (int i = 0; i < g; i++) {
                System.out.print("*");
            }
            System.out.println();
            gradDistIndex--;
        }
    }

    public void printGrades() {
        System.out.print("Point average (all): " + this.avgGrade(this.grades) + "\n"  // Corrected to avgGrade for all grades
                + "Point average (passing): " + this.avgGradePass() + "\n"  // Correctly calls avgGradePass for passing grades
                + "Pass percentage: " + this.passPercentage() + "\n");

        gradeDistribution();
    }
}

