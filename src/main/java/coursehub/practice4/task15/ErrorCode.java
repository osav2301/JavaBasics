package coursehub.practice4.task15;

public enum ErrorCode {
    COURSE_CLOSED,
    PREREQUISITE_MISSING,
    DUPLICATE_ENROLLMENT, // domain rejections
    INVALID_STUDENT,
    INVALID_COURSE,      // domain validation
    STORAGE_UNAVAILABLE, // infra (enrollment)
    IMPORT_MALFORMED_RECORD,
    IMPORT_STORAGE_UNAVAILABLE // infra (import)
}
