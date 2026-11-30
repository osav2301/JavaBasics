package coursehub.practice4.task15;

import coursehub.practice3.task15.LimitedCourse;
import coursehub.practice3.task15.Student;

public record PrereqPolicy(LimitedCourse course, Student student) implements EnrollmentPolicy {
    public EnrollmentResult check()
    {
        String req = course.getPrerequisites();
        if (req == null || req.isEmpty())
            return new EnrollmentResult.Accepted();
        java.util.Set<String> done = new java.util.HashSet<>(
                java.util.Arrays.asList(student.getCompletedCourses().split("_")));
        for (String id : req.split("_"))
            if (!done.contains(id))
                return new EnrollmentResult.Rejected(
                        EnrollmentResult.Rejected.Reason.PREREQUISITE_MISSING, "Missing: " + id);
        return new EnrollmentResult.Accepted();
    }
}
