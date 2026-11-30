package coursehub.practice4.task15;

import coursehub.practice3.task15.LimitedCourse;

public record SpacePolicy(LimitedCourse course) implements EnrollmentPolicy {
    public EnrollmentResult check()
    {
        return course.getSpaceLeft() > 0 ? new EnrollmentResult.Accepted()
                                         : new EnrollmentResult.WaitListed();
    }
}
