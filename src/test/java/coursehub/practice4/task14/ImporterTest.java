package coursehub.practice4.task14;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import org.junit.jupiter.api.Test;

class ImporterTest {
    static final class FakeReader extends Reader {
        private final List script;
        private final IOException closeError;
        private int pos = 0;
        private int reads = 0;

        FakeReader(List<Object> script, IOException closeError)
        {
            this.script = script;
            this.closeError = closeError;
        }

        @Override
        public Record readNext() throws MalformedRecordException
        {
            reads++;
            if (pos >= script.size())
                return null;
            Object item = script.get(pos++);
            if (item instanceof MalformedRecordException e)
                throw e;
            return (Record)item;
        }

        @Override
        public void close() throws IOException
        {
            if (closeError != null)
                throw closeError;
        }

        int reads()
        {
            return reads;
        }
    }

    @Test
    void success_publishesAllRecords() throws Exception
    {
        List<Record> target = new ArrayList<>();
        FakeReader reader = new FakeReader(List.of(new Record(1, "a"), new Record(2, "b")), null);

        new Importer().importAll(reader, target);

        assertEquals(2, target.size());
        assertEquals(3, reader.reads());
    }

    @Test
    void malformed_primaryException_noPartialPublish()
    {
        MalformedRecordException bad = new MalformedRecordException(2, "bad record at index 2");
        FakeReader reader
                = new FakeReader(List.of(new Record(1, "a"), new Record(2, "b"), bad), null);
        List<Record> target = new ArrayList<>();

        MalformedRecordException thrown = assertThrows(
                MalformedRecordException.class, () -> new Importer().importAll(reader, target));

        assertSame(bad, thrown);
        assertEquals(0, thrown.getSuppressed().length);
        assertEquals(2, thrown.getRecordIndex());
        assertEquals(3, reader.reads());
        assertTrue(target.isEmpty());
    }

    @Test
    void malformed_and_closeError_closeIsSuppressed()
    {
        MalformedRecordException bad = new MalformedRecordException(1, "bad at index 1");
        IOException closeError = new IOException("close failed");
        FakeReader reader = new FakeReader(List.of(new Record(1, "a"), bad), closeError);
        List<Record> target = new ArrayList<>();

        MalformedRecordException thrown = assertThrows(
                MalformedRecordException.class, () -> new Importer().importAll(reader, target));

        assertSame(bad, thrown);
        assertEquals(1, thrown.getSuppressed().length);
        assertSame(closeError, thrown.getSuppressed()[0]);
        assertEquals(1, thrown.getRecordIndex());
        assertTrue(target.isEmpty());
    }

    @Test
    void closeError_only_IOException_noPartialPublish()
    {
        IOException closeError = new IOException("close failed");
        FakeReader reader
                = new FakeReader(List.of(new Record(1, "a"), new Record(2, "b")), closeError);
        List<Record> target = new ArrayList<>();

        IOException thrown
                = assertThrows(IOException.class, () -> new Importer().importAll(reader, target));

        assertSame(closeError, thrown);
        assertTrue(target.isEmpty());
    }
}
