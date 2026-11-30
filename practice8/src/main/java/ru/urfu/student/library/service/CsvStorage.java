package ru.urfu.student.library.service;

import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVParser;
import org.apache.commons.csv.CSVPrinter;
import org.apache.commons.csv.CSVRecord;
import ru.urfu.student.library.model.Book;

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

    public List<Book> load() {
        List<Book> books = new ArrayList<>();
        File file = new File(filePath);
        if (!file.exists()) {
            return books;
        }
        try (Reader reader = new FileReader(file, StandardCharsets.UTF_8);
             CSVParser parser = CSVFormat.DEFAULT.builder()
                     .setHeader("title", "author", "year")
                     .setSkipHeaderRecord(true)
                     .build()
                     .parse(reader)) {
            for (CSVRecord record : parser) {
                String title = record.get("title");
                String author = record.get("author");
                int year = Integer.parseInt(record.get("year"));
                books.add(new Book(title, author, year));
            }
        } catch (IOException e) {
            System.out.println("Ошибка чтения файла: " + e.getMessage());
        }
        return books;
    }

    public void save(List<Book> books) {
        try (Writer writer = new FileWriter(filePath, StandardCharsets.UTF_8);
             CSVPrinter printer = new CSVPrinter(writer, CSVFormat.DEFAULT.builder()
                     .setHeader("title", "author", "year")
                     .build())) {
            for (Book b : books) {
                printer.printRecord(b.getTitle(), b.getAuthor(), b.getYear());
            }
        } catch (IOException e) {
            System.out.println("Ошибка записи файла: " + e.getMessage());
        }
    }
}
