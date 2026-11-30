package coursehub.practice4.task15;

import coursehub.practice3.task15.Student;

public final class ImportStudentsUseCase {
    private final StudentRepository repository;

    public ImportStudentsUseCase(StudentRepository repository)
    {
        this.repository = java.util.Objects.requireNonNull(repository, "repository");
    }

    public ImportOutcome importFrom(Reader reader)
    {
        java.util.Objects.requireNonNull(reader, "reader");
        java.util.List<Student> buffer = new java.util.ArrayList<>();
        try (reader) {
            Student s;
            while ((s = reader.readNext()) != null)
                buffer.add(s);
        } catch (MalformedRecordException e) {
            return new ImportOutcome.Failed(
                    ErrorCode.IMPORT_MALFORMED_RECORD, "malformed record", e);
        } catch (java.io.IOException e) {
            return new ImportOutcome.Failed(
                    ErrorCode.IMPORT_STORAGE_UNAVAILABLE, "reader close failed", e);
        }

        try {
            repository.saveAll(buffer);
        } catch (java.io.IOException e) {
            return new ImportOutcome.Failed(ErrorCode.STORAGE_UNAVAILABLE, "save failed", e);
        }
        return new ImportOutcome.Success(buffer.size());
    }
}
