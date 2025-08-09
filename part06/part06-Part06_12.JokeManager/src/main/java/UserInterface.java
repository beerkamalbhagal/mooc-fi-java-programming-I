import java.util.Scanner;

public class UserInterface {
    private JokeManager jokeM;
    private Scanner scanner;

    public UserInterface(JokeManager jokeM, Scanner scanner){
        this.jokeM = jokeM;
        this.scanner = scanner;
    }

    public void start(){
        while(true){
            System.out.println("Command: " + "\n"
                                    + "1 - add a joke\n" 
                                    + "2 - draw a joke\n"
                                    + "3 - list jokes\n"
                                    + "X - stop\n");
            String input = scanner.nextLine();
            if(input.equals("1")){
                String writeJoke = scanner.nextLine();
                jokeM.addJoke(writeJoke);
            } else if (input.equals("2")){
                System.out.println(jokeM.drawJoke());
            } else if (input.equals("3")){
                jokeM.printJokes();
            } else if (input.equals("X")){
                break;
            } else {
                System.out.println("Unknown command.");
            }
        }
    }
}
