package tv.codely.mooc.enrollments.domain;

import org.junit.jupiter.api.Test;
import tv.codely.mooc.courses.domain.CourseId;
import tv.codely.mooc.courses.domain.CourseIdMother;
import tv.codely.mooc.students.domain.StudentId;
import tv.codely.mooc.students.domain.StudentIdMother;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertFalse;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

final class EnrollmentShould {

    @Test
    void be_created_with_valid_data() {
        StudentId studentId = StudentIdMother.random();
        CourseId courseId = CourseIdMother.random();

        Enrollment enrollment = new Enrollment("e1", studentId, courseId);

        assertEquals(studentId, enrollment.studentId());
        assertEquals(courseId, enrollment.courseId());
    }

    @Test
    void expose_its_id() {
        Enrollment enrollment = new Enrollment("e1", StudentIdMother.random(), CourseIdMother.random());

        assertEquals("e1", enrollment.id());
    }

    @Test
    void fail_when_id_is_null() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Enrollment(null, StudentIdMother.random(), CourseIdMother.random())
        );
    }

    @Test
    void fail_when_id_is_blank() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Enrollment("  ", StudentIdMother.random(), CourseIdMother.random())
        );
    }

    @Test
    void fail_when_student_id_is_null() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Enrollment("e1", null, CourseIdMother.random())
        );
    }

    @Test
    void fail_when_course_id_is_null() {
        assertThrows(
            IllegalArgumentException.class,
            () -> new Enrollment("e1", StudentIdMother.random(), null)
        );
    }

    @Test
    void match_same_student_and_same_course() {
        StudentId studentId = StudentIdMother.random();
        CourseId courseId = CourseIdMother.random();
        Enrollment enrollment = new Enrollment("e1", studentId, courseId);

        assertTrue(enrollment.matches(studentId, courseId));
    }

    @Test
    void not_match_a_different_student() {
        CourseId courseId = CourseIdMother.random();
        Enrollment enrollment = new Enrollment("e1", StudentIdMother.random(), courseId);

        assertFalse(enrollment.matches(StudentIdMother.random(), courseId));
    }

    @Test
    void not_match_a_different_course() {
        StudentId studentId = StudentIdMother.random();
        Enrollment enrollment = new Enrollment("e1", studentId, CourseIdMother.random());

        assertFalse(enrollment.matches(studentId, CourseIdMother.random()));
    }
}
