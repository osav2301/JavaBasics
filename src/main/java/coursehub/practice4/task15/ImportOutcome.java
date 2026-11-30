package coursehub.practice4.task15;

public sealed interface ImportOutcome {
    record Success(int recordsImported) implements ImportOutcome {}
    record Failed(ErrorCode code, String message, Throwable cause) implements ImportOutcome {
        public Failed
        {
            java.util.Objects.requireNonNull(cause, "cause must be preserved");
        }
    }
}
