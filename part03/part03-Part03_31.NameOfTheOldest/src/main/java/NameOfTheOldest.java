
import java.util.Scanner;

public class NameOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
      
        int big = 0;
        String oldName = "";
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            String[] parts = input.split(",");
            String name = parts[0];
            int age = Integer.valueOf(parts[1]);
            
            for (int i = 0; i < parts.length; i++){
                if (age > big){
                    big = age;
                    oldName = name;
                }
            }
        }
        System.out.println("Name of the oldest: " + oldName);
    }
}
