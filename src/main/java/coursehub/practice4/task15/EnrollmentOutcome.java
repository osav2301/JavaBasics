package coursehub.practice4.task15;

public sealed interface EnrollmentOutcome {
    record Accepted() implements EnrollmentOutcome {}
    record Waitlisted() implements EnrollmentOutcome {}
    record Rejected(ErrorCode code, String message, Throwable cause) implements EnrollmentOutcome {
        public Rejected(ErrorCode code, String message)
        {
            this(code, message, null);
        }
    }
    record InfraError(ErrorCode code, String message, Throwable cause)
            implements EnrollmentOutcome {
        public InfraError
        {
            java.util.Objects.requireNonNull(cause, "cause must be preserved");
        }
    }
}
