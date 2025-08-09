import java.util.ArrayList;

public class Hold {
    private int weightLim;
    private ArrayList<Suitcase> suitcases;

    public Hold(int weightLim) {
        this.weightLim = weightLim;
        this.suitcases = new ArrayList<>();
    }

    public void addSuitcase(Suitcase suitcase) {
        if (this.getCurrentWeight() + suitcase.totalWeight() <= this.weightLim) {
            this.suitcases.add(suitcase);
        }
    }

    public int getCurrentWeight() {
        int weight = 0;
        for (Suitcase s : this.suitcases) {
            weight += s.totalWeight();
        }
        return weight;
    }
    public String toString() {
        int weight = this.getCurrentWeight();
        return this.suitcases.size() + " suitcases (" + weight + " kg)";
    }

    public void printItems() {
        for (Suitcase s : this.suitcases) {
            s.printItems();
        }
    }
}