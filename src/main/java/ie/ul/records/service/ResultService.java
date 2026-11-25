package ie.ul.records.service;

import ie.ul.records.model.ModuleResult;
import ie.ul.records.model.ProgrammeModule;
import ie.ul.records.model.Registration;
import ie.ul.records.storage.ModuleRepository;
import ie.ul.records.storage.ProgrammeRepository;
import ie.ul.records.storage.RegistrationRepository;
import ie.ul.records.storage.ResultRepository;
import ie.ul.records.storage.StudentRepository;

import java.io.IOException;

/** Validates and records a module-result attempt. */
public class ResultService {

    private final StudentRepository students;
    private final ProgrammeRepository programmes;
    private final ModuleRepository modules;
    private final RegistrationRepository registrations;
    private final ResultRepository results;
    private final GradeService grades;

    /**
     * Creates a result service with the repositories and grade rules it requires.
     * @param students student repository
     * @param programmes programme and curriculum repository
     * @param modules module repository
     * @param registrations registration repository
     * @param results result repository
     * @param grades grade validation service
     */
    public ResultService(StudentRepository students, ProgrammeRepository programmes,
            ModuleRepository modules, RegistrationRepository registrations,
            ResultRepository results, GradeService grades) {
        if (students == null || programmes == null || modules == null || registrations == null
                || results == null || grades == null) {
            throw new IllegalArgumentException("ResultService dependencies must not be null");
        }
        this.students = students;
        this.programmes = programmes;
        this.modules = modules;
        this.registrations = registrations;
        this.results = results;
        this.grades = grades;
    }

    /**
     * Validates the result against the records, registration, curriculum and grade scale.
     * @param result result attempt to validate and save
     * @throws IOException if a repository cannot be read or written
     * @throws IllegalArgumentException if a validation rule fails
     */
    public void record(ModuleResult result) throws IOException {
        if (result == null) {
            throw new IllegalArgumentException("result must not be null");
        }
        requireKnownRecords(result);
        requireRegistered(result);
        requireNewAttempt(result);
        requireInCurriculum(result);
        grades.validate(result.getParticipationType(), result.getGradeCode());
        results.save(result);
    }

    /** Rule 1: the student, programme and module must exist. */
    private void requireKnownRecords(ModuleResult r) throws IOException {
        if (students.findById(r.getStudentId()).isEmpty()
                || programmes.findById(r.getProgrammeCode()).isEmpty()
                || modules.findById(r.getModuleCode()).isEmpty()) {
            throw new IllegalArgumentException("Unknown student, programme or module");
        }
    }

    /** Rule 2: the student must be registered for that programme year. */
    private void requireRegistered(ModuleResult r) throws IOException {
        for (Registration registration : registrations.findByStudent(r.getStudentId())) {
            if (registration.getProgrammeCode().equals(r.getProgrammeCode())
                    && registration.getAcademicYear().equals(r.getAcademicYear())
                    && registration.getPart() == r.getPart()
                    && registration.getYearOfStudy() == r.getYearOfStudy()) {
                return;
            }
        }
        throw new IllegalArgumentException("Student is not registered on this programme, part and year for "
                + r.getAcademicYear());
    }

    /** Rule 3: a result ID and student/module attempt number must be new. */
    private void requireNewAttempt(ModuleResult r) throws IOException {
        if (results.findById(r.getResultId()).isPresent()) {
            throw new IllegalArgumentException("Result ID already exists");
        }
        for (ModuleResult existing : results.findAll()) {
            if (existing.getStudentId().equals(r.getStudentId())
                    && existing.getProgrammeCode().equals(r.getProgrammeCode())
                    && existing.getModuleCode().equals(r.getModuleCode())
                    && existing.getAttemptNumber() == r.getAttemptNumber()) {
                throw new IllegalArgumentException("Attempt " + r.getAttemptNumber()
                        + " already recorded for this student and module");
            }
        }
    }

    /** Rule 4: the module must belong to this programme, part and year of study. */
    private void requireInCurriculum(ModuleResult r) throws IOException {
        for (ProgrammeModule entry : programmes.findProgrammeModules(r.getProgrammeCode())) {
            if (entry.getModuleCode().equals(r.getModuleCode())
                    && entry.getPart() == r.getPart()
                    && entry.getYearOfStudy() == r.getYearOfStudy()) {
                return;
            }
        }
        throw new IllegalArgumentException("Module is not in this programme year's curriculum");
    }
}
