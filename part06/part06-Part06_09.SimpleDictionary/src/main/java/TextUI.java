import java.util.Scanner;

public class TextUI {
    private Scanner scanner;
    private SimpleDictionary simpDic;
    
    public TextUI(Scanner scanner, SimpleDictionary simpDic){
        this.scanner = scanner;
        this.simpDic = simpDic;
    }

    public void start(){
        while(true){
            System.out.print("Command: ");
            String command = scanner.nextLine();
            
            if(command.equals("end")){
                System.out.println("Bye bye!");
                break;
            } else if(command.equals("add")){
                System.out.print("Word: ");
                String word = scanner.nextLine();
                System.out.print("Translation: ");
                String trans = scanner.nextLine();
                simpDic.add(word, trans);
            } else if(command.equals("search")){
                System.out.print("To be translated: ");
                String trans = scanner.nextLine();
                String translated = this.simpDic.translate(trans);
                
                if(translated == null){
                    System.out.println("Word " + trans + " was not found");
                } else {
                    System.out.println("Translation: " + translated);
                }
            } else {
                System.out.println("Unknown command");
            }
        }
    }
}
