package ie.ul.records.storage;

import java.io.IOException;
import java.util.List;
import java.util.Optional;

/**
 * Common contract for every repository: load all records, find one by ID, save one.
 *
 * @param <T> the domain type stored by the repository
 */
public interface Repository<T> {

    /**
     * Returns every record, in file order.
     *
     * @return all records
     * @throws IOException if the CSV file cannot be read
     */
    List<T> findAll() throws IOException;

    /**
     * Finds one record by its ID.
     *
     * @param id the record's identifier
     * @return the record, or an empty Optional if there is none
     * @throws IOException if the CSV file cannot be read
     */
    Optional<T> findById(String id) throws IOException;

    /**
     * Saves a record: replaces the row with the same ID, or adds a new row.
     *
     * @param item the record to save
     * @throws IOException if the CSV file cannot be read or written
     */
    void save(T item) throws IOException;
}
