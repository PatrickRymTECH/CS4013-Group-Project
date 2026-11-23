package ie.ul.records.service;

import ie.ul.records.model.Registration;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;

/**
 * Registers students on programmes.
 */
public class RegistrationService {

    private final StudentRepository students;
    private final ProgrammeRepository programmes;
    private final RegistrationRepository registrations;

    /**
     * Creates a registration service.
     *
     * @param students the student repository
     * @param programmes the programme repository
     * @param registrations the registration repository
     */
    public RegistrationService(StudentRepository students,
            ProgrammeRepository programmes,
            RegistrationRepository registrations) {
        this.students = students;
        this.programmes = programmes;
        this.registrations = registrations;
    }

    /**
     * Saves a registration after checking that its student and programme exist.
     *
     * @param registration the registration to save
     * @throws IOException if a data file cannot be read or written
     * @throws IllegalArgumentException if the student or programme does not exist
     */
    public void register(Registration registration) throws IOException {
        if (students.findById(registration.getStudentId()).isEmpty()) {
            throw new IllegalArgumentException("Unknown student: " + registration.getStudentId());
        }
        if (programmes.findById(registration.getProgrammeCode()).isEmpty()) {
            throw new IllegalArgumentException("Unknown programme: "
                    + registration.getProgrammeCode());
        }
        registrations.save(registration);
    }
}
