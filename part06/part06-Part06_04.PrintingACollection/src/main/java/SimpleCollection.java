
import java.util.ArrayList;

public class SimpleCollection {

    private String name;
    private ArrayList<String> elements;

    public SimpleCollection(String name) {
        this.name = name;
        this.elements = new ArrayList<>();
    }

    public void add(String element) {
        this.elements.add(element);
    }

    public ArrayList<String> getElements() {
        return this.elements;
    }
    
    @Override
    public String toString(){
        String print = "The collection " + this.name;

        if (this.elements.isEmpty()){
            return print + " is empty.";
        } else if (this.elements.size() == 1){
            print += " has 1 element:\n";
            for (String e : elements){
                print += e;
            }
        } else if (this.elements.size() > 1){
            print += " has " + this.elements.size() + " elements:\n";
            for (String e : elements){
                if (e.equals(this.elements.get(elements.size() - 1))){
                    print += e;
                } else{
                    print += e + "\n";
                }
            }
        }
        return print;

    }

}
