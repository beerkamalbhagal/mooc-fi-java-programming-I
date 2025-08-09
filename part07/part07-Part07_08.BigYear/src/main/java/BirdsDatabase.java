import java.util.ArrayList;

public class BirdsDatabase {
    private ArrayList<Bird> birds;

    public BirdsDatabase(){
        this.birds = new ArrayList<>();
    }

    public void addBird(Bird bird){
        birds.add(bird);
    }

    public void printBirdsDatabase(){
        for(Bird b : birds){
            System.out.println(b);
        }
    }

    public void printBird(String name){
        for(Bird b : birds){
            if(b.getName().equals(name)){
                System.out.println(b);
            }
        }
    }

    public void addObservation(String name){
        for(Bird b : birds){
            if(b.getName().equals(name)){
                b.addObservation();
            }
        }
    }


}
