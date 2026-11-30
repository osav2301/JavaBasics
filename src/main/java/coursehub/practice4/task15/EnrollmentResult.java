package coursehub.practice4.task15;

public sealed interface EnrollmentResult {
    record Accepted() implements EnrollmentResult {}
    record WaitListed() implements EnrollmentResult {}
    record Rejected(Reason reason, String message) implements EnrollmentResult {
        public enum Reason { CLOSED, PREREQUISITE_MISSING, DUPLICATE }
    }
}
