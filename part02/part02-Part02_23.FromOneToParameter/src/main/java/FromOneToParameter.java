import java.util.Scanner;

public class FromOneToParameter {

    public static void main(String[] args) {
        printUntilNumber(2);
    }
    public static void printUntilNumber(int numT ) {
        for(int i = 1; i <= numT; i++){
            System.out.println(i);
        }
    }

}
