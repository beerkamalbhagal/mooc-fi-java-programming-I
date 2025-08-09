
import java.util.Scanner;

public class LiquidContainers {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int firstCont = 0;
        int secondCont = 0;

        while (true) {
            System.out.println("\nFirst: " + firstCont + "/100\n"
                            + "Second: " + secondCont + "/100");
            String input = scan.nextLine();
            if (input.equals("quit")) {
                break;
            }
            
            String[] split = input.split(" ");
            String command = split[0];
            int num = Integer.valueOf(split[1]);

            if (command.equals("add")){
                if (num <= 0){
                    firstCont += 0;
                } else if (num > 0){
                    if (firstCont + num > 100){
                        firstCont = 100;
                    } else {
                        firstCont += num;
                    }
                } 
            } else if (command.equals("move")){
                if (num <= 0){
                    firstCont -= 0;
                } else if (num > 0){
                    if (num > firstCont){
                        secondCont += firstCont;
                        firstCont = 0;
                    } else {
                        firstCont -= num;
                        secondCont += num;
                    }

                    if ( secondCont > 100){
                        secondCont = 100;
                    }
                }    
            } else if (command.equals("remove")){
                if (num > 0){
                    if (num > secondCont){
                        secondCont = 0;
                    } else {
                        secondCont -= num;
                    }
                } 
            }


        }
    }

}
