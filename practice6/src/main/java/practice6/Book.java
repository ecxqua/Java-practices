package practice6;

public class Book {
    private String title;
    private Author author;
    private ItemStatus status;

    public Book(String title, Author author, ItemStatus status) {
        this.title = title;
        this.author = author;
        this.status = status;
    }

    public String getTitle() {
        return title;
    }

    public Author getAuthor() {
        return author;
    }

    public ItemStatus getStatus() {
        return status;
    }

    public void printAction() {
        switch (status) {
            case AVAILABLE -> System.out.println(title + " — можно взять в библиотеке.");
            case BORROWED -> System.out.println(title + " — сейчас на руках у читателя.");
            case RESERVED -> System.out.println(title + " — отложена по заявке.");
        }
    }

    @Override
    public String toString() {
        return title + " (" + author.name() + "), статус: " + status.getLabel();
    }
}
