package coursehub.practice4.task15;

import static org.junit.jupiter.api.Assertions.*;

import coursehub.practice3.task15.Student;
import java.io.IOException;
import java.util.List;
import org.junit.jupiter.api.Test;

class ImportStudentsUseCaseTest {
    static Student s(int age)
    {
        return new Student(age, "");
    }

    @Test
    void success_importsAll_closesReader()
    {
        var repo = new Fakes.FakeStudentRepo();
        var reader = new Fakes.FakeReader(List.of(s(20), s(21)), null, null);
        var out = new ImportStudentsUseCase(repo).importFrom(reader);

        assertInstanceOf(ImportOutcome.Success.class, out);
        assertEquals(2, ((ImportOutcome.Success)out).recordsImported());
        assertTrue(reader.closed);
        assertNotNull(repo.saved);
        assertEquals(2, repo.saved.size());
    }

    @Test
    void malformed_primaryCausePreserved_noPartialSave()
    {
        var m = new MalformedRecordException("bad");
        var repo = new Fakes.FakeStudentRepo();
        var reader = new Fakes.FakeReader(List.of(s(20), m), null, null);

        var out = new ImportStudentsUseCase(repo).importFrom(reader);

        assertInstanceOf(ImportOutcome.Failed.class, out);
        var f = (ImportOutcome.Failed)out;
        assertEquals(ErrorCode.IMPORT_MALFORMED_RECORD, f.code());
        assertSame(m, f.cause());
        assertNull(repo.saved);
    }

    @Test
    void malformed_readerStillClosed()
    {
        var m = new MalformedRecordException("bad");
        var reader = new Fakes.FakeReader(List.of(m), null, null);
        new ImportStudentsUseCase(new Fakes.FakeStudentRepo()).importFrom(reader);
        assertTrue(reader.closed);
    }

    @Test
    void malformed_withCloseError_closeErrorSuppressed()
    {
        var m = new MalformedRecordException("bad");
        var io = new IOException("close failed");
        var reader = new Fakes.FakeReader(List.of(s(20), m), io, null);
        var repo = new Fakes.FakeStudentRepo();

        var out = new ImportStudentsUseCase(repo).importFrom(reader);
        var f = (ImportOutcome.Failed)out;

        assertSame(m, f.cause());
        assertEquals(1, m.getSuppressed().length);
        assertSame(io, m.getSuppressed()[0]);
        assertNull(repo.saved);
    }

    @Test
    void closeError_only_mapsToStorageCode()
    {
        var io = new IOException("close failed");
        var reader = new Fakes.FakeReader(List.of(s(20)), io, null);
        var repo = new Fakes.FakeStudentRepo();

        var out = new ImportStudentsUseCase(repo).importFrom(reader);
        var f = (ImportOutcome.Failed)out;

        assertEquals(ErrorCode.IMPORT_STORAGE_UNAVAILABLE, f.code());
        assertSame(io, f.cause());
        assertNull(repo.saved);
    }

    @Test
    void storageFailure_onSave_mapsToStorage_noPartialPublish()
    {
        var io = new IOException("disk full");
        var repo = new Fakes.FakeStudentRepo();
        repo.saveError = io;
        var reader = new Fakes.FakeReader(List.of(s(20), s(21)), null, null);

        var out = new ImportStudentsUseCase(repo).importFrom(reader);
        var f = (ImportOutcome.Failed)out;

        assertEquals(ErrorCode.STORAGE_UNAVAILABLE, f.code());
        assertSame(io, f.cause());
        assertNull(repo.saved);
    }

    @Test
    void programmingError_readerThrowsNPE_propagates()
    {
        var reader = new Fakes.FakeReader(List.of(), null, new NullPointerException("bug"));
        assertThrows(
                NullPointerException.class,
                () -> new ImportStudentsUseCase(new Fakes.FakeStudentRepo()).importFrom(reader));
    }

    @Test
    void programmingError_nullReader_throwsNPE()
    {
        assertThrows(
                NullPointerException.class,
                () -> new ImportStudentsUseCase(new Fakes.FakeStudentRepo()).importFrom(null));
    }
}
