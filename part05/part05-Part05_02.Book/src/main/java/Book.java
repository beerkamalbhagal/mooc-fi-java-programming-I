public class Book {
    private String theAuthor;
    private String theName;
    private int thePages;

    public Book(String author, String name, int pages){
        this.theAuthor = author;
        this.theName = name;
        this.thePages = pages;
    }

    public String getAuthor(){
        return theAuthor;
    }

    public String getName(){
        return theName;
    }

    public int getPages(){
        return thePages;
    }

    @Override
    public String toString(){
        return this.theAuthor + ", " + this.theName + ", " + this.thePages + " pages";
    }
}
