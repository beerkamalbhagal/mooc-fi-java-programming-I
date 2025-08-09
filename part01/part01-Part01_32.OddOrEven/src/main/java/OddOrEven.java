
import java.util.Scanner;

public class OddOrEven {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);

        // Write your program here 

        System.out.println("Give a number:");
        int numb = Integer.valueOf(scan.nextLine());

        if (numb % 2 == 0){
            System.out.println("Number " + numb + " is even.");
        } else {
            System.out.println("Number " + numb + " is odd.");
        }
    }
}
