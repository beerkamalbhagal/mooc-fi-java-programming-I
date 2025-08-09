
import java.util.Scanner;

public class DifferentTypesOfInput {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Write your program here
        System.out.println("Give a string:");
        String sentence = scan.nextLine();
        System.out.println("Give an integer:");
        int integerz = Integer.valueOf(scan.nextLine());
        System.out.println("Give a double:");
        double doublez = Double.valueOf(scan.nextLine());
        System.out.println("Give a boolean:");
        boolean bool = Boolean.valueOf(scan.nextLine());

        System.out.println("You gave the string " + sentence);
        System.out.println("You gave the integer " + integerz);
        System.out.println("You gave the double " + doublez);
        System.out.println("You gave the boolean " + bool);
    }
}
