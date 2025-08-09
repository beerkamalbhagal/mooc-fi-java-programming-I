
import java.util.Scanner;

public class AgeOfTheOldest {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
      
        int big = 0;
        while (true) {
            String input = scanner.nextLine();
            if (input.equals("")) {
                break;
            }

            String[] parts = input.split(",");
            int age = Integer.valueOf(parts[1]); 
            for (int i = 0; i < parts.length; i++){
                if (age > big){
                    big = age;
                }
            }
        }
        System.out.println("Age of the oldest: " + big);
    }
}
