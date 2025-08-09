public class Bird {
    private String name;
    private String latinName;
    private int observations;
    public Object getName;

    public Bird(String name, String latinName, int observations){
        this.name = name;
        this.latinName = latinName;
        this.observations = observations;
    }

    public Bird(String name, String latinName){
        this.name = name;
        this.latinName = latinName;
        this.observations = 0;
    }

    public String getName(){
        return name;
    }

    public String getLatinName(){
        return latinName;
    }

    public void addObservation(){
        observations++;
    }

    @Override
    public String toString(){
        if(observations > 1){
            return name + " (" + latinName + ") : " + observations + " observations";           
        } else {
            return name + " (" + latinName + ") : " + observations + " observation";
        }
    }

}
