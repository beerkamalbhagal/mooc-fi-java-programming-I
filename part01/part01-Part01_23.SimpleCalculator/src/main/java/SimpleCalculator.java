
import java.util.Scanner;

public class SimpleCalculator {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Write your program here
        System.out.println("Give the first number:");
        int numb1 = Integer.valueOf(scanner.nextLine());
        System.out.println("Give the second number:");
        int numb2 = Integer.valueOf(scanner.nextLine());
        
        int add = numb1 + numb2;
        int subtract = numb1 - numb2;
        int multiply = numb1 * numb2;
        double divide = (double) numb1/numb2;

        System.out.println(numb1 + " + " + numb2 + " = " + add);
        System.out.println(numb1 + " - " + numb2 + " = " + subtract);
        System.out.println(numb1 + " * " + numb2 + " = " + multiply);
        System.out.println(numb1 + " / " + numb2 + " = " + divide);
    
    }
}
