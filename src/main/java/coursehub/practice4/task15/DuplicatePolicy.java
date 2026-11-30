package coursehub.practice4.task15;

public record DuplicatePolicy(boolean alreadyEnrolled) implements EnrollmentPolicy {
    public EnrollmentResult check()
    {
        return alreadyEnrolled
                ? new EnrollmentResult.Rejected(
                          EnrollmentResult.Rejected.Reason.DUPLICATE, "Already enrolled")
                : new EnrollmentResult.Accepted();
    }
}
