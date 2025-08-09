
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Scanner;

public class RecipeSearch {

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        RecipeList recipeList = new RecipeList();
        System.out.print("File to read: ");
        String fileName = scanner.nextLine();

        try(Scanner scan = new Scanner(Paths.get(fileName))){
            ArrayList<String> lines = new ArrayList<>();
            while (scan.hasNextLine()){
                String name = scan.nextLine();
                int time = Integer.valueOf(scan.nextLine());
                ArrayList<String> ingredients = new ArrayList<>();
                String ingredient = scan.nextLine();

                while(scan.hasNextLine()){
                    if (ingredient.isEmpty()){
                        break;
                    } 

                    ingredients.add(ingredient);
                    ingredient = scan.nextLine();
                }

                Recipe recipe = new Recipe(name, time, ingredients);
                recipeList.addRecipe(recipe);
            }



        } catch (Exception e){
            System.out.println("Error: " + e.getMessage());
        } 

        UserInterface ui = new UserInterface(scanner, recipeList);
        ui.start(recipeList);
    }

}
