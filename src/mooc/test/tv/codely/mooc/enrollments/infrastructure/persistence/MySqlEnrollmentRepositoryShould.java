package tv.codely.mooc.enrollments.infrastructure.persistence;

import jakarta.transaction.Transactional;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import tv.codely.mooc.MoocContextInfrastructureTestCase;
import tv.codely.mooc.courses.domain.CourseIdMother;
import tv.codely.mooc.enrollments.domain.Enrollment;
import tv.codely.mooc.enrollments.domain.EnrollmentRepository;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

@Transactional
class MySqlEnrollmentRepositoryShould extends MoocContextInfrastructureTestCase {

    @Autowired
    private EnrollmentRepository repository;

    @Test
    void save_and_find_enrollments_of_a_student() {
        String studentId = uuid();
        Enrollment enrollment = new Enrollment(uuid(), studentId, CourseIdMother.random());

        repository.save(enrollment);

        List<Enrollment> result = repository.searchByStudent(studentId);
        assertEquals(1, result.size());
        assertEquals(enrollment.id(), result.get(0).id());
        assertEquals(enrollment.courseId(), result.get(0).courseId());
    }

    @Test
    void return_only_enrollments_of_that_student() {
        String studentId = uuid();
        repository.save(new Enrollment(uuid(), studentId, CourseIdMother.random()));
        repository.save(new Enrollment(uuid(), uuid(), CourseIdMother.random()));

        assertEquals(1, repository.searchByStudent(studentId).size());
    }

    @Test
    void return_empty_list_for_unknown_student() {
        assertTrue(repository.searchByStudent(uuid()).isEmpty());
    }

    private String uuid() {
        return UUID.randomUUID().toString();
    }
}
