package ru.urfu.student.bmi.io;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import ru.urfu.student.bmi.exception.InvalidMeasurementException;
import ru.urfu.student.bmi.service.History;
import ru.urfu.student.bmi.model.Entry;
import ru.urfu.student.bmi.model.HeightUnit;

public class CsvStorage {
    private final Path file;

    public CsvStorage(Path file) { this.file = file.toAbsolutePath(); }

    public History load() throws IOException {
        History history = new History();
        if (Files.notExists(file)) return history;
        try (var reader = Files.newBufferedReader(file);
             var parser = CSVFormat.DEFAULT.parse(reader)) {
            for (var row : parser) {
                try {
                    if (row.size() != 3) throw new IllegalArgumentException();
                    history.add(new Entry(HeightUnit.valueOf(row.get(0)),
                            Double.parseDouble(row.get(1)), Double.parseDouble(row.get(2))));
                } catch (IllegalArgumentException | InvalidMeasurementException ex) {
                    throw new IOException("Некорректная запись CSV №" + row.getRecordNumber(), ex);
                }
            }
        } catch (UncheckedIOException ex) {
            throw new IOException("Ошибка чтения CSV: " + ex.getCause().getMessage(), ex.getCause());
        }
        return history;
    }

    public void saveWith(History history, Entry next) throws IOException {
        Path temp = Files.createTempFile(file.getParent(), "bmi-", ".tmp");
        try {
            try (var printer = new CSVPrinter(Files.newBufferedWriter(temp), CSVFormat.DEFAULT)) {
                for (Entry entry : history.entries()) write(printer, entry);
                write(printer, next);
            }
            Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
            history.add(next);
        } finally {
            Files.deleteIfExists(temp);
        }
    }

    private void write(CSVPrinter printer, Entry entry) throws IOException {
        printer.printRecord(entry.unit(), entry.massKg(), entry.height());
    }
}
