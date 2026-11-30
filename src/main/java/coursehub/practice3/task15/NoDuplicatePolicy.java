package coursehub.practice3.task15;

public record NoDuplicatePolicy(boolean alreadyEnrolled) implements EnrollmentPolicy {
    public EnrollmentResult check()
    {
        return alreadyEnrolled ? new Rejected("DUPLICATE") : new Accepted();
    }
}
