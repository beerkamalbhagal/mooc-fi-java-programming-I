import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private Grades grades;

    public UserInterface(Scanner scanner, Grades grades){
        this.scanner = scanner;
        this.grades = grades;
    }

    public void start(){
        System.out.println("Enter point totals, -1 stops:");
        while(true){
            int userGrades = Integer.valueOf(scanner.nextLine());
            if(userGrades == -1){
                grades.printGrades();
                break;
            } else{
                grades.addGrade(userGrades);
            }
        }
    }
}
