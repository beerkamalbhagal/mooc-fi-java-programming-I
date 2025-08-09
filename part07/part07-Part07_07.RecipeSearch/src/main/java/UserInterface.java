import java.util.Scanner;

public class UserInterface {
    private Scanner scanner;
    private RecipeList recipeList;

    public UserInterface(Scanner scanner, RecipeList recipeList){
        this.scanner = scanner;
        this.recipeList = recipeList;
    }

    public void start(RecipeList recipeList2){
        System.out.println("\nCommands:" + "\n"
                        + "list - lists the recipes\n"
                        + "stop - stops the program\n"
                        + "find name - searches recipes by name\n"
                        + "find cooking time - searches recipes by cooking time\n"
                        + "find ingredient - searches recipes by ingredient");
        while(true){
            System.out.print("\nEnter command: ");
            String command = scanner.nextLine();
            
            if(command.equals("stop")){
                break;
            } else if (command.equals("list")){
                System.out.println("\nRecipes: ");
                recipeList.printRecipeList();
            } else if (command.equals("find name")){
                System.out.print("Searched word: ");
                String word = scanner.nextLine();
                System.out.println("\nRecipes: ");
                recipeList.printName(word);
            } else if (command.equals("find cooking time")){
                System.out.print("Max cooking time: ");
                String word = scanner.nextLine();
                System.out.println("\nRecipes: ");
                recipeList.printTime(word);
            } else if (command.equals("find ingredient")){
                System.out.print("Ingredient: ");
                String word = scanner.nextLine();
                System.out.println("\nRecipes: ");
                recipeList.printIngredients(word);
            } else {
                System.out.println("Unknown command!");
            }
        }
    }
}
