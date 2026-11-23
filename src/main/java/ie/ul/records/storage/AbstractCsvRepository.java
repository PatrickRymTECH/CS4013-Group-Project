package ie.ul.records.storage;

import java.io.IOException;
import java.nio.file.Path;
import java.util.List;
import java.util.Optional;

/** Shared find/save behaviour for CSV repositories. */
public abstract class AbstractCsvRepository<T> implements Repository<T> {

    private final Path file;

    protected AbstractCsvRepository(Path file) {
        this.file = file;
    }

    protected Path getFile() {
        return file;
    }

    protected abstract T fromRow(java.util.Map<String, String> row);

    protected abstract java.util.Map<String, String> toRow(T item);

    protected abstract String getId(T item);

    @Override
    public List<T> findAll() throws IOException {
        java.util.ArrayList<T> items = new java.util.ArrayList<>();
        for (java.util.Map<String, String> row : CsvReader.readAll(file)) {
            items.add(fromRow(row));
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

        java.util.List<java.util.Map<String, String>> rows =
                new java.util.ArrayList<>();
        for (T existing : items) {
            rows.add(toRow(existing));
        }
        CsvWriter.writeAll(file, header(), rows);
    }

    protected abstract List<String> header();
}
