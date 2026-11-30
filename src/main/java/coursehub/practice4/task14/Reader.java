package coursehub.practice4.task14;

import java.io.IOException;

public abstract class Reader implements AutoCloseable {
    public abstract Record readNext() throws MalformedRecordException;

    @Override
    public abstract void close() throws IOException;
}
