package tv.codely.mooc.enrollments.infrastructure;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tv.codely.mooc.students.domain.Student;
import tv.codely.mooc.students.domain.StudentId;
import tv.codely.mooc.students.domain.StudentRepository;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

final class StudentRepositoryLookupShould {

    private StudentRepository       repository;
    private StudentRepositoryLookup lookup;

    @BeforeEach
    void setUp() {
        repository = mock(StudentRepository.class);
        lookup     = new StudentRepositoryLookup(repository);
    }

    @Test
    void return_true_when_student_exists() {
        String id = UUID.randomUUID().toString();
        when(repository.searchAll()).thenReturn(List.of(studentWithId(id)));

        assertTrue(lookup.exists(id));
    }

    @Test
    void return_false_when_student_does_not_exist() {
        when(repository.searchAll()).thenReturn(List.of(studentWithId(UUID.randomUUID().toString())));

        assertFalse(lookup.exists(UUID.randomUUID().toString()));
    }

    @Test
    void return_false_when_there_are_no_students() {
        when(repository.searchAll()).thenReturn(List.of());

        assertFalse(lookup.exists(UUID.randomUUID().toString()));
    }

    private Student studentWithId(String id) {
        return new Student(new StudentId(id), "Ana", "Pérez", "ana@mail.com");
    }
}