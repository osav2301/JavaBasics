package coursehub.practice4.task15;

import coursehub.practice3.task15.LimitedCourse;
import coursehub.practice3.task15.Student;

public final class EnrollStudentUseCase {
    private final StudentRepository students;
    private final CourseRepository courses;

    public EnrollStudentUseCase(StudentRepository students, CourseRepository courses)
    {
        this.students = java.util.Objects.requireNonNull(students, "students");
        this.courses = java.util.Objects.requireNonNull(courses, "courses");
    }

    public EnrollmentOutcome enroll(long studentId, long courseId, boolean alreadyEnrolled)
    {
        Student student;
        LimitedCourse course;
        try {
            student = students.findById(studentId);
            course = courses.findLimitedById(courseId);
        } catch (java.io.IOException e) {
            return new EnrollmentOutcome.InfraError(
                    ErrorCode.STORAGE_UNAVAILABLE, "storage unavailable", e);
        }

        if (student == null)
            return new EnrollmentOutcome.Rejected(ErrorCode.INVALID_STUDENT, "student not found");
        if (course == null)
            return new EnrollmentOutcome.Rejected(ErrorCode.INVALID_COURSE, "course not found");

        EnrollmentResult r = new AllPolicy(java.util.List.of(
                                                   new OpenPolicy(course),
                                                   new SpacePolicy(course),
                                                   new PrereqPolicy(course, student),
                                                   new DuplicatePolicy(alreadyEnrolled)))
                                     .check();
        return switch (r) {
            case EnrollmentResult.Accepted a -> new EnrollmentOutcome.Accepted();
            case EnrollmentResult.WaitListed w -> new EnrollmentOutcome.Waitlisted();
            case EnrollmentResult.Rejected rej ->
                new EnrollmentOutcome.Rejected(mapCode(rej.reason()), rej.message());
        };
    }

    private static ErrorCode mapCode(EnrollmentResult.Rejected.Reason reason)
    {
        return switch (reason) {
            case CLOSED -> ErrorCode.COURSE_CLOSED;
            case PREREQUISITE_MISSING -> ErrorCode.PREREQUISITE_MISSING;
            case DUPLICATE -> ErrorCode.DUPLICATE_ENROLLMENT;
        };
    }
}
