package practice4;

public class Book extends LibraryItem {
    private String author;
    private int pages;

    public Book(String title, int year, String author, int pages) {
        super(title, year);
        this.author = author;
        this.pages = pages;
    }

    @Override
    public String getInfo() {
        return "Книга: " + super.getInfo() + ", автор: " + author + ", стр.: " + pages;
    }
}
