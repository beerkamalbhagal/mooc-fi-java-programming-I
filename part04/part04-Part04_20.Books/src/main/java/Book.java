public class Book {
    private String title;
    private int pages;
    private int year;

    public Book(String bookTitle, int bookPages, int bookYear){
        this.title = bookTitle;
        this.pages = bookPages;
        this.year = bookYear;
    }

    public String getTitle(){
        return title;
    }

    public int getPages(){
        return pages;
    }

    public int getYear(){
        return year;
    }

    @Override
    public String toString(){
        return this.title + ", " + this.pages + " pages, " + this.year;
    }
}

