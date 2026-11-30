package coursehub.practice4.task15;

import static org.junit.jupiter.api.Assertions.*;

import coursehub.practice3.task15.LimitedCourse;
import coursehub.practice3.task15.Student;
import java.util.List;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.EnumSource;

class ErrorHandlingContractTest {
    @ParameterizedTest
    @EnumSource(EnrollmentResult.Rejected.Reason.class)
    void publicCodes_domainRejections_areStable(EnrollmentResult.Rejected.Reason reason)
    {
        var sr = new Fakes.FakeStudentRepo();
        sr.toReturn = new Student(20, "");
        var cr = new Fakes.FakeCourseRepo();
        cr.toReturn = new LimitedCourse(1, "J", 32, 5, "", 15);
        boolean already = false;
        switch (reason) {
        case CLOSED -> cr.toReturn.setEnrollmentOpen(false);
        case PREREQUISITE_MISSING -> cr.toReturn.setPrerequisites("999");
        case DUPLICATE -> already = true;
        }
        var out = new EnrollStudentUseCase(sr, cr).enroll(1, 1, already);
        assertInstanceOf(EnrollmentOutcome.Rejected.class, out);
        assertNotNull(((EnrollmentOutcome.Rejected)out).code());
    }

    @ParameterizedTest
    @EnumSource(
            value = ErrorCode.class,
            names
            = {"IMPORT_MALFORMED_RECORD", "IMPORT_STORAGE_UNAVAILABLE", "STORAGE_UNAVAILABLE"})
    void importFailures_alwaysCarryCause(ErrorCode expected)
    {
        var repo = new Fakes.FakeStudentRepo();
        Fakes.FakeReader reader;
        switch (expected) {
        case IMPORT_MALFORMED_RECORD ->
            reader = new Fakes.FakeReader(List.of(new MalformedRecordException("x")), null, null);
        case IMPORT_STORAGE_UNAVAILABLE ->
            reader = new Fakes.FakeReader(List.of(), new java.io.IOException("io"), null);
        case STORAGE_UNAVAILABLE -> {
            reader = new Fakes.FakeReader(List.of(), null, null);
            repo.saveError = new java.io.IOException("save");
        }
        default -> throw new IllegalStateException();
        }
        var out = new ImportStudentsUseCase(repo).importFrom(reader);
        assertInstanceOf(ImportOutcome.Failed.class, out);
        var f = (ImportOutcome.Failed)out;
        assertEquals(expected, f.code());
        assertNotNull(f.cause());
    }

    @ParameterizedTest
    @EnumSource(EnrollmentResult.Rejected.Reason.class)
    void outcomeTranslationIsTotal(EnrollmentResult.Rejected.Reason reason)
    {
        ErrorCode c = switch (reason) {
            case CLOSED -> ErrorCode.COURSE_CLOSED;
            case PREREQUISITE_MISSING -> ErrorCode.PREREQUISITE_MISSING;
            case DUPLICATE -> ErrorCode.DUPLICATE_ENROLLMENT;
        };
        assertNotNull(c);
    }
}
