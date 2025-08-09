
public class Apartment {

    private int rooms;
    private int squares;
    private int princePerSquare;

    public Apartment(int rooms, int squares, int pricePerSquare) {
        this.rooms = rooms;
        this.squares = squares;
        this.princePerSquare = pricePerSquare;
    }

    public boolean largerThan(Apartment compared){
        if(compared.squares < this.squares ){
            return true;
        }

        if(compared.squares > this.squares){
            return false;
        }
    
        return false;
    }

    public int priceDifference(Apartment compared){
        if(compared.princePerSquare * compared.squares < this.princePerSquare * this.squares){
            int difference = (this.princePerSquare * this.squares) - (compared.princePerSquare * compared.squares); 
            return difference;
        }

        if(compared.princePerSquare * compared.squares > this.princePerSquare * this.squares){
            int difference = (compared.princePerSquare * compared.squares) - (this.princePerSquare * this.squares); 
            return difference;
        }
    
        return -1;
    }

    public boolean moreExpensiveThan(Apartment compared){
        if(compared.princePerSquare * compared.squares < this.princePerSquare * this.squares){
            return true;
        }

        if(compared.princePerSquare * compared.squares > this.princePerSquare * this.squares){
            return false;
        }
    
        return false;
    }
    

}
