package ie.ul.records.storage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.Optional;

/**
 * Shared find/save behaviour for CSV repositories. A subclass only says how to turn a CSV
 * row into an object and back, how to get an object's ID, and what the header is.
 *
 * @param <T> the domain type stored by the repository
 */
public abstract class AbstractCsvRepository<T> implements Repository<T> {

    private final Path file;

    /**
     * Creates a repository that reads and writes the given CSV file.
     *
     * @param file the CSV file to read and write
     */
    protected AbstractCsvRepository(Path file) {
        this.file = file;
    }

    /**
     * Returns the CSV file this repository uses.
     *
     * @return the CSV file
     */
    protected Path getFile() {
        return file;
    }

    /**
     * Converts one CSV row into a domain object.
     *
     * @param row the row, keyed by column name
     * @return the domain object built from the row
     */
    protected abstract T fromRow(Map<String, String> row);

    /**
     * Converts a domain object into a CSV row.
     *
     * @param item the domain object
     * @return the row, keyed by column name
     */
    protected abstract Map<String, String> toRow(T item);

    /**
     * Returns the ID used to find and replace a record.
     *
     * @param item the domain object
     * @return its ID
     */
    protected abstract String getId(T item);

    @Override
    public List<T> findAll() throws IOException {
        ArrayList<T> items = new ArrayList<>();
        for (Map<String, String> row : CsvReader.readAll(file)) {
            try {
                items.add(fromRow(row));
            } catch (IllegalArgumentException e) {
                throw new IOException(getFile() + ": invalid row " + row + ": " + e.getMessage(), e);
            }
        }
        return items;
    }

    @Override
    public Optional<T> findById(String id) throws IOException {
        for (T item : findAll()) {
            if (getId(item).equals(id)) {
                return Optional.of(item);
            }
        }
        return Optional.empty();
    }

    @Override
    public void save(T item) throws IOException {
        if (item == null) {
            throw new IllegalArgumentException("item must not be null");
        }
        List<T> items = findAll();
        boolean replaced = false;
        for (int i = 0; i < items.size(); i++) {
            if (getId(items.get(i)).equals(getId(item))) {
                items.set(i, item);
                replaced = true;
                break;
            }
        }
        if (!replaced) {
            items.add(item);
        }

        List<Map<String, String>> rows =
                new ArrayList<>();
        for (T existing : items) {
            rows.add(toRow(existing));
        }
        CsvWriter.writeAll(file, header(), rows);
    }

    /**
     * Returns the CSV column names, in the order they are written.
     *
     * @return the header columns
     */
    protected abstract List<String> header();
}
