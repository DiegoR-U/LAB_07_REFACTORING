package tv.codely.mooc.enrollments.infrastructure;

import tv.codely.mooc.enrollments.domain.StudentLookup;
import tv.codely.mooc.students.domain.StudentRepository;
import tv.codely.shared.domain.Service;

@Service
public final class StudentRepositoryLookup implements StudentLookup {
    private final StudentRepository repository;

    public StudentRepositoryLookup(StudentRepository repository) {
        this.repository = repository;
    }

    @Override
    public boolean exists(String studentId) {
        return repository.searchAll().stream()
            .anyMatch(student -> student.id().value().equals(studentId));
    }
}