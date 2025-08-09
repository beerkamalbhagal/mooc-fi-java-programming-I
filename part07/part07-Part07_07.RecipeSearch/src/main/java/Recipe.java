import java.util.ArrayList;

public class Recipe {
    private String name;
    private int time;
    private ArrayList<String> list;

    public Recipe(String name, int time, ArrayList list){
        this.name = name;
        this.time = time;
        this.list = list;
    }

    public String getName(){
        return name;
    }

    public int getTime(){
        return time;
    }

    public ArrayList<String> getList(){
        return list;
    }

    @Override
    public String toString(){
        return name + ", cooking time: " + time;
    }
}
