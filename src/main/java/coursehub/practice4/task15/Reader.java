package coursehub.practice4.task15;

import coursehub.practice3.task15.Student;

public abstract class Reader implements AutoCloseable {
    public abstract Student readNext() throws MalformedRecordException;
    @Override
    public abstract void close() throws java.io.IOException;
}
