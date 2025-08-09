
import java.util.Scanner;

public class LiquidContainers2 {

    public static void main(String[] args) {
       
        Scanner scan = new Scanner(System.in);
        Container firstCont = new Container();
        Container secondCont = new Container();
       
        while (true) {
            System.out.println("\nFirst: " + firstCont + "\n"
                            + "Second: " + secondCont);
            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }
            
            String[] split = input.split(" ");
            String command = split[0];
            int num = Integer.valueOf(split[1]);

            if (command.equals("add")){
                firstCont.add(num);
            } else if (command.equals("move")){
                if (num > 0){
                    int move = 0;
                    if (num > firstCont.contains()){
                        move = firstCont.contains();
                    } else {
                        move = num;
                    }
                firstCont.remove(move);
                secondCont.add(move);
                }
            } else if (command.equals("remove")){
                if (num > 0){
                secondCont.remove(num);
                }
            }
        }
    }
}
