import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private BirdsDatabase birdsDatabase;

    public UserInterface(Scanner scanner, BirdsDatabase birdsDatabase){
        this.scanner = scanner;
        this.birdsDatabase = birdsDatabase;
    }

    public void start(){
        while(true){
            System.out.print("? ");
            String input = scanner.nextLine();
            
            if(input.contains("Quit")){
                break;
            } else if(input.contains("Add")){
                System.out.print("Name: ");
                String name = scanner.nextLine();
                System.out.print("Name in Latin: ");
                String latinName = scanner.nextLine();
                Bird bird = new Bird(name, latinName);
                birdsDatabase.addBird(bird);
            } else if(input.contains("Observation")){
                System.out.print("Bird: ");
                String birdName = scanner.nextLine();
                birdsDatabase.addObservation(birdName);
            } else if(input.contains("All")){
                birdsDatabase.printBirdsDatabase();
            } else if(input.contains("One")){
                System.out.print("Bird? ");
                String bird = scanner.nextLine();
                birdsDatabase.printBird(bird);
            } else{
                System.out.println("Unknown command!");
            }
        }
    }
}
