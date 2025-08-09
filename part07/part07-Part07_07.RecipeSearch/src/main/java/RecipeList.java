import java.util.ArrayList;

public class RecipeList {
    private ArrayList<Recipe> recipes;
    
    public RecipeList(){
        this.recipes = new ArrayList<>();
    }

    public void addRecipe(Recipe recipe){
        recipes.add(recipe);
    }

    public void printName(String recipeName){
        if(recipes.isEmpty()){
            System.out.println("Name is not found for this recipe!");
        } else {
            for (Recipe r : recipes){
                if (r.getName().contains(recipeName)){
                    System.out.println(r);
                }
            }
        }
    }

    public void printTime(String recipeTime){
        if(recipes.isEmpty()){
            System.out.println("Time is not found for this recipe!");
        } else {
            for (Recipe r : recipes){
                if (r.getTime() <= Integer.valueOf(recipeTime)){
                    System.out.println(r);
                }
            }
        }
    }

    public void printIngredients(String recipeIngredients){
        if(recipes.isEmpty()){
            System.out.println("Ingredients are not found for this recipe!");
        } else {
            for (Recipe r : recipes){
                for(String ingredient : r.getList()){
                    if (ingredient.equals(recipeIngredients)){
                        System.out.println(r);
                        break;
                    }
                }
            }
        }
    }

    public void printRecipeList(){
        for (Recipe r : recipes){
            System.out.println(r);
        }
    }

    public void add(Recipe recipe) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'add'");
    }
}
