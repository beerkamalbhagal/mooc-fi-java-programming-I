
import java.util.Scanner;

public class SquareRootOfSum {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        int num1 = Integer.valueOf(scanner.nextLine());
        int num2 = Integer.valueOf(scanner.nextLine());
        double root = Math.sqrt(num1 + num2);
        int myroot = (int) root;
        System.out.println(myroot);
    }
}
