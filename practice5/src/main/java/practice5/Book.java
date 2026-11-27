package practice5;

public class Book extends LibraryItem {
    private String author;

    public Book(String title, int year, String author) {
        super(title, year);
        this.author = author;
    }

    @Override
    public String getCategory() {
        return "Книга";
    }

    @Override
    public String toString() {
        return super.toString() + ", автор: " + author;
    }
}
