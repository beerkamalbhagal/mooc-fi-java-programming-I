
import java.util.Scanner;

public class AVClub {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        
        while(true){
        String word = scanner.nextLine();
            if (word.equals("")){
                break;
            } 
            String[] pieces = word.split(" ");
            
            for(String part: pieces){
                if (part.contains("av")){
                    System.out.println(part);
                }
            }
        }


    }
}
