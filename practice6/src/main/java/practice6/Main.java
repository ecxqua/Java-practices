package practice6;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

// Практическая работа 6: enum, switch и record
public class Main {
    public static void main(String[] args) {
        Author a1 = new Author("Толстой Л.Н.", 1828);
        Author a2 = new Author("Булгаков М.А.", 1891);
        Author a3 = new Author("Достоевский Ф.М.", 1821);

        List<Author> authors = new ArrayList<>(List.of(a1, a2, a3));
        Collections.sort(authors);
        System.out.println("Авторы по алфавиту: " + authors);

        List<Book> books = List.of(
            new Book("Война и мир", a1, ItemStatus.AVAILABLE),
            new Book("Мастер и Маргарита", a2, ItemStatus.BORROWED),
            new Book("Идиот", a3, ItemStatus.RESERVED)
        );

        for (Book book : books) {
            System.out.println(book);
            book.printAction();
        }
    }
}
