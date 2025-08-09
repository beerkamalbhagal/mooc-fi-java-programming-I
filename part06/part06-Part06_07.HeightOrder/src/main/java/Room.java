import java.util.ArrayList;

public class Room {
    private ArrayList<Person> people;

    public Room (){
        this.people = new ArrayList<>();
    }

    public void add(Person person){
        this.people.add(person);
    }

    public boolean isEmpty(){
        if(this.people.isEmpty()){
            return true;
        }
        return false;
    }

    public ArrayList<Person> getPersons(){
        return this.people;
    }

    public Person shortest(){
        if(this.people.isEmpty()){
            return null;
        }

        Person shortP = this.people.get(0);
        for (Person p : people){
            if (p.getHeight() < shortP.getHeight()){
                shortP = p;
            }
        }

        return shortP;
    }

    public Person take(){
        if(this.people.isEmpty()){
            return null;
        }

        Person shortP = shortest();
        this.people.remove(shortP);
        return shortP;

    }
}
