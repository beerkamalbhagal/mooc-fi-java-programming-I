import java.util.ArrayList;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {
        // implement here your program that uses the TelevisionProgram class

        ArrayList<TelevisionProgram> programs = new ArrayList<>();
        Scanner scanner = new Scanner(System.in);

        while(true){
            System.out.print("Name: ");
            String name = scanner.nextLine();
            if (name.isEmpty()){
                break;
            }
            System.out.print("Duration: ");
            int time = Integer.valueOf(scanner.nextLine());
            programs.add(new TelevisionProgram(name, time));
        }

        System.out.print("Program's maximum duration? ");
        int max = Integer.valueOf(scanner.nextLine());

        for (TelevisionProgram details:programs){
            if (details.getDuration() <= max){
                System.out.println(details);
            }
        }

    }
}
