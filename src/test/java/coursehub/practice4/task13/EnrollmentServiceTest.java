package coursehub.practice4.task13;

import static org.junit.jupiter.api.Assertions.*;

import coursehub.practice3.task15.*;
import java.util.List;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class EnrollmentServiceTest {
    private LimitedCourse course;
    private Student student;

    @BeforeEach
    void setUp()
    {
        course = new LimitedCourse(1L, "Java", 20, 5, "", 18);
        student = new Student(20, "");
    }

    private EnrollmentService service(boolean alreadyEnrolled)
    {
        return new EnrollmentService(
                List.of(new EnrollmentOpenPolicy(student, course),
                        new SpaceLimitPolicy(student, course),
                        new PrerequisitesPolicy(student, course),
                        new NoDuplicatePolicy(alreadyEnrolled)));
    }

    @Test
    void r1_closed()
    {
        course.setEnrollmentOpen(false);
        EnrollmentResult r = service(false).check();
        assertInstanceOf(Rejected.class, r);
        assertEquals("Enrollment is closed", r.getCause());
    }

    @Test
    void r2_full_goes_to_waitlist()
    {
        course.setSpaceLeft(0);
        EnrollmentResult r = service(false).check();
        assertInstanceOf(WaitListed.class, r);
        assertEquals("Course is already full, place in wait list", r.getCause());
    }

    @Test
    void r3_prerequisite_missing()
    {
        course.setPrerequisites("10_20");
        student = new Student(20, "10");
        EnrollmentResult r = service(false).check();
        assertInstanceOf(Rejected.class, r);
        assertEquals(
                "Havent finished required courses: "
                        + course.getPrerequisites().replace("_", " and "),
                r.getCause());
    }

    @Test
    void r4_duplicate()
    {
        EnrollmentResult r = service(true).check();
        assertInstanceOf(Rejected.class, r);
        assertEquals("DUPLICATE", r.getCause());
    }

    @Test
    void r5_accepted()
    {
        assertInstanceOf(Accepted.class, service(false).check());
    }
}
