package tv.codely.mooc.enrollments.application.search;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import tv.codely.mooc.courses.domain.CourseIdMother;
import tv.codely.mooc.enrollments.domain.Enrollment;
import tv.codely.mooc.enrollments.domain.EnrollmentRepository;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

final class SearchStudentEnrollmentsShould {

    private static final String STUDENT_ID = "s1";

    private EnrollmentRepository     repository;
    private SearchStudentEnrollments searcher;

    @BeforeEach
    void setUp() {
        repository = mock(EnrollmentRepository.class);
        searcher   = new SearchStudentEnrollments(repository);
    }

    @Test
    void return_enrollments_of_the_student() {
        Enrollment enrollment = new Enrollment("e1", STUDENT_ID, CourseIdMother.random());
        when(repository.searchByStudent(STUDENT_ID)).thenReturn(List.of(enrollment));

        List<Enrollment> result = searcher.search(STUDENT_ID);

        assertEquals(List.of(enrollment), result);
    }

    @Test
    void return_empty_list_when_student_has_no_enrollments() {
        when(repository.searchByStudent(STUDENT_ID)).thenReturn(List.of());

        assertTrue(searcher.search(STUDENT_ID).isEmpty());
    }
}