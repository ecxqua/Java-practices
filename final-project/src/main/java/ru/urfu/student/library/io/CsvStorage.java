package ru.urfu.student.library.io;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import ru.urfu.student.library.model.Author;
import ru.urfu.student.library.model.Book;
import ru.urfu.student.library.model.ItemStatus;
import ru.urfu.student.library.model.LibraryItem;
import ru.urfu.student.library.model.Magazine;

import java.io.File;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.io.Reader;
import java.io.Writer;
import java.nio.charset.StandardCharsets;
import java.util.ArrayList;
import java.util.List;

public class CsvStorage {
    private final String filePath;

    public CsvStorage(String filePath) {
        this.filePath = filePath;
    }

    public List<LibraryItem> load() {
        List<LibraryItem> items = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return items;
        }
        try (Reader reader = new FileReader(file, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader("type", "title", "year", "status", "extra1", "extra2")
                     .setSkipHeaderRecord(true)
                     .build()
                     .parse(reader)) {
            for (CSVRecord record : parser) {
                String type = record.get("type");
                String title = record.get("title");
                int year = Integer.parseInt(record.get("year"));
                ItemStatus status = ItemStatus.valueOf(record.get("status"));
                if ("BOOK".equals(type)) {
                    String authorName = record.get("extra1");
                    int birthYear = Integer.parseInt(record.get("extra2"));
                    items.add(new Book(title, year, status, new Author(authorName, birthYear)));
                } else if ("MAGAZINE".equals(type)) {
                    int issue = Integer.parseInt(record.get("extra1"));
                    items.add(new Magazine(title, year, status, issue));
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка загрузки: " + e.getMessage());
        }
        return items;
    }

    public void save(List<LibraryItem> items) {
        try (Writer writer = new FileWriter(filePath, StandardCharsets.UTF_8);
             CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT.builder()
                     .setHeader("type", "title", "year", "status", "extra1", "extra2")
                     .build())) {
            for (LibraryItem item : items) {
                if (item instanceof Book book) {
                    printer.printRecord("BOOK", book.getTitle(), book.getYear(),
                            book.getStatus().name(), book.getAuthor().name(), book.getAuthor().birthYear());
                } else if (item instanceof Magazine mag) {
                    printer.printRecord("MAGAZINE", mag.getTitle(), mag.getYear(),
                            mag.getStatus().name(), mag.getIssueNumber(), 0);
                }
            }
        } catch (IOException e) {
            System.out.println("Ошибка сохранения: " + e.getMessage());
        }
    }
}
