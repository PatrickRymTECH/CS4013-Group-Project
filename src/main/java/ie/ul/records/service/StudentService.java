package ie.ul.records.service;

import ie.ul.records.model.Student;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;
import java.util.Optional;

/**
 * Adds and finds students (menu options 1 and 10).
 */
public class StudentService {

    private final StudentRepository repository;

    /**
     * Creates the service.
     *
     * @param repository where students are stored
     */
    public StudentService(StudentRepository repository) {
        this.repository = repository;
    }

    /**
     * Adds a new student.
     *
     * @param student the student to add
     * @throws IOException if the student file cannot be read or written
     * @throws IllegalArgumentException if a student with the same ID already exists
     */
    public void create(Student student) throws IOException {
        if (repository.findById(student.getStudentId()).isPresent()) {
            throw new IllegalArgumentException(
                    "Student " + student.getStudentId() + " already exists");
        }
        repository.save(student);
    }

    /**
     * Finds a student by ID.
     *
     * @param studentId the student ID
     * @return the student, or an empty Optional if there is none
     * @throws IOException if the student file cannot be read
     */
    public Optional<Student> find(String studentId) throws IOException {
        return repository.findById(studentId);
    }
}
