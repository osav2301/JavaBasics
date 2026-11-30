package coursehub.practice4.task15;

import coursehub.practice3.task15.LimitedCourse;

public record OpenPolicy(LimitedCourse course) implements EnrollmentPolicy {
    public EnrollmentResult check()
    {
        return course.isEnrollmentOpen()
                ? new EnrollmentResult.Accepted()
                : new EnrollmentResult.Rejected(
                          EnrollmentResult.Rejected.Reason.CLOSED, "Enrollment is closed");
    }
}
