package ru.urfu.student.bmi.io;

import java.io.IOException;
import java.io.UncheckedIOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;
import org.apache.commons.csv.CSVFormat;
import org.apache.commons.csv.CSVPrinter;
import ru.urfu.student.bmi.exception.InvalidMeasurementException;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import org.apache.commons.csv.CSVRecord;
import ru.urfu.student.bmi.model.RectangularPrismSurfaceMeasurement;
import ru.urfu.student.bmi.model.Entry;
import ru.urfu.student.bmi.model.HeightUnit;

public class CsvStorage<T> {
    private final Path file;
    private final Function<CSVRecord, T> decode;
    private final Function<T, List<?>> encode;

    private CsvStorage(Path file, Function<CSVRecord, T> decode, Function<T, List<?>> encode) {
        this.file = file.toAbsolutePath();
        this.decode = decode;
        this.encode = encode;
    }

    public static CsvStorage<Entry> bmi(Path file) {
        return new CsvStorage<>(file,
                row -> new Entry(HeightUnit.valueOf(row.get(0)),
                        Double.parseDouble(row.get(1)), Double.parseDouble(row.get(2))),
                entry -> List.of(entry.unit(), entry.massKg(), entry.height()));
    }

    public static CsvStorage<RectangularPrismSurfaceMeasurement> surfaces(Path file) {
        return new CsvStorage<>(file,
                row -> new RectangularPrismSurfaceMeasurement(Double.parseDouble(row.get(0)),
                        Double.parseDouble(row.get(1)), Double.parseDouble(row.get(2))),
                surface -> List.of(surface.lengthMetres(), surface.widthMetres(), surface.heightMetres()));
    }

    public List<T> load() throws IOException {
        List<T> history = new ArrayList<>();
        if (Files.notExists(file)) return history;
        try (var reader = Files.newBufferedReader(file);
             var parser = CSVFormat.DEFAULT.parse(reader)) {
            for (var row : parser) {
                try {
                    if (row.size() != 3) throw new IllegalArgumentException();
                    history.add(decode.apply(row));
                } catch (IllegalArgumentException | InvalidMeasurementException ex) {
                    throw new IOException(file + " — некорректная запись CSV №" + row.getRecordNumber(), ex);
                }
            }
        } catch (UncheckedIOException ex) {
            throw new IOException("Ошибка чтения CSV: " + ex.getCause().getMessage(), ex.getCause());
        }
        return history;
    }

    public void saveWith(List<T> history, T next) throws IOException {
        Path temp = Files.createTempFile(file.getParent(), "history-", ".tmp");
        try {
            try (var printer = new CSVPrinter(Files.newBufferedWriter(temp), CSVFormat.DEFAULT)) {
                for (T entry : history) printer.printRecord(encode.apply(entry));
                printer.printRecord(encode.apply(next));
            }
            Files.move(temp, file, StandardCopyOption.ATOMIC_MOVE, StandardCopyOption.REPLACE_EXISTING);
        } finally {
            Files.deleteIfExists(temp);
        }
    }
}
