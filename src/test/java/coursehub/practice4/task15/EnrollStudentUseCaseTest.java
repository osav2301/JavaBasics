package coursehub.practice4.task15;

import static org.junit.jupiter.api.Assertions.*;

import coursehub.practice3.task15.LimitedCourse;
import coursehub.practice3.task15.Student;
import java.io.IOException;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class EnrollStudentUseCaseTest {
    static EnrollStudentUseCase build(Fakes.FakeStudentRepo sr, Fakes.FakeCourseRepo cr)
    {
        return new EnrollStudentUseCase(sr, cr);
    }
    static Fakes.FakeStudentRepo okStudent()
    {
        var r = new Fakes.FakeStudentRepo();
        r.toReturn = new Student(20, "");
        return r;
    }
    static Fakes.FakeCourseRepo okCourse()
    {
        var r = new Fakes.FakeCourseRepo();
        r.toReturn = new LimitedCourse(1, "Java", 32, 5, "", 10);
        return r;
    }

    @Test
    void accepted_allPoliciesPass()
    {
        var out = build(okStudent(), okCourse()).enroll(1, 1, false);
        assertInstanceOf(EnrollmentOutcome.Accepted.class, out);
    }

    @Test
    void waitlisted_whenNoSpaceLeft()
    {
        var cr = okCourse();
        cr.toReturn.setSpaceLeft(0);
        var out = build(okStudent(), cr).enroll(1, 1, false);
        assertInstanceOf(EnrollmentOutcome.Waitlisted.class, out);
    }

    @ParameterizedTest
    @EnumSource(EnrollmentResult.Rejected.Reason.class)
    void rejected_mapsToStableCode(EnrollmentResult.Rejected.Reason reason)
    {
        var sr = okStudent();
        var cr = okCourse();
        boolean already = false;
        switch (reason) {
        case CLOSED -> cr.toReturn.setEnrollmentOpen(false);
        case PREREQUISITE_MISSING -> {
            cr.toReturn.setPrerequisites("10");
            sr.toReturn = new Student(20, "");
        }
        case DUPLICATE -> already = true;
        }
        var out = build(sr, cr).enroll(1, 1, already);
        assertInstanceOf(EnrollmentOutcome.Rejected.class, out);
        ErrorCode expected = switch (reason) {
            case CLOSED -> ErrorCode.COURSE_CLOSED;
            case PREREQUISITE_MISSING -> ErrorCode.PREREQUISITE_MISSING;
            case DUPLICATE -> ErrorCode.DUPLICATE_ENROLLMENT;
        };
        assertEquals(expected, ((EnrollmentOutcome.Rejected)out).code());
    }

    @Test
    void rejected_invalidStudent()
    {
        var sr = okStudent();
        sr.toReturn = null;
        var out = build(sr, okCourse()).enroll(1, 1, false);
        assertInstanceOf(EnrollmentOutcome.Rejected.class, out);
        assertEquals(ErrorCode.INVALID_STUDENT, ((EnrollmentOutcome.Rejected)out).code());
    }

    @Test
    void rejected_invalidCourse()
    {
        var cr = okCourse();
        cr.toReturn = null;
        var out = build(okStudent(), cr).enroll(1, 1, false);
        assertInstanceOf(EnrollmentOutcome.Rejected.class, out);
        assertEquals(ErrorCode.INVALID_COURSE, ((EnrollmentOutcome.Rejected)out).code());
    }

    @Test
    void infraError_studentRepo_causePreserved()
    {
        var sr = okStudent();
        var io = new IOException("db down");
        sr.findError = io;
        var out = build(sr, okCourse()).enroll(1, 1, false);
        assertInstanceOf(EnrollmentOutcome.InfraError.class, out);
        var ie = (EnrollmentOutcome.InfraError)out;
        assertEquals(ErrorCode.STORAGE_UNAVAILABLE, ie.code());
        assertSame(io, ie.cause()); // cause preserved
    }

    @Test
    void infraError_courseRepo_causePreserved()
    {
        var cr = okCourse();
        var io = new IOException("db down");
        cr.findError = io;
        var out = build(okStudent(), cr).enroll(1, 1, false);
        assertInstanceOf(EnrollmentOutcome.InfraError.class, out);
        assertSame(io, ((EnrollmentOutcome.InfraError)out).cause());
    }

    @Test
    void programmingError_repoThrowsNPE_propagates()
    {
        var sr = okStudent();
        sr.findBug = new NullPointerException("bug");
        assertThrows(NullPointerException.class, () -> build(sr, okCourse()).enroll(1, 1, false));
    }

    @Test
    void programmingError_nullRepo_constructorThrowsNPE()
    {
        assertThrows(NullPointerException.class, () -> new EnrollStudentUseCase(null, okCourse()));
    }
}
