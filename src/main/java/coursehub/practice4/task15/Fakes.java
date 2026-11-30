package coursehub.practice4.task15;

import coursehub.practice3.task15.LimitedCourse;
import coursehub.practice3.task15.Student;
import java.io.IOException;
import java.util.*;

class Fakes {
    static final class FakeStudentRepo implements StudentRepository {
        Student toReturn;
        IOException findError;
        RuntimeException findBug;
        List<Student> saved;
        IOException saveError;
        int findCalls, saveCalls;

        public Student findById(long id) throws IOException
        {
            findCalls++;
            if (findBug != null)
                throw findBug;
            if (findError != null)
                throw findError;
            return toReturn;
        }
        public void saveAll(List<Student> s) throws IOException
        {
            saveCalls++;
            if (saveError != null)
                throw saveError;
            saved = new ArrayList<>(s);
        }
    }

    static final class FakeCourseRepo implements CourseRepository {
        LimitedCourse toReturn;
        IOException findError;

        public LimitedCourse findLimitedById(long id) throws IOException
        {
            if (findError != null)
                throw findError;
            return toReturn;
        }
    }

    static final class FakeReader extends Reader {
        final List<Object> script;
        final IOException closeError;
        final RuntimeException readBug;
        int pos = 0, reads = 0;
        boolean closed = false;
        int closeCalls = 0;

        FakeReader(List<Object> script, IOException closeError, RuntimeException readBug)
        {
            this.script = script;
            this.closeError = closeError;
            this.readBug = readBug;
        }
        public Student readNext() throws MalformedRecordException
        {
            reads++;
            if (readBug != null)
                throw readBug;
            if (pos >= script.size())
                return null;
            Object item = script.get(pos++);
            if (item instanceof MalformedRecordException m)
                throw m;
            return (Student)item;
        }
        public void close() throws IOException
        {
            closed = true;
            closeCalls++;
            if (closeError != null)
                throw closeError;
        }
    }
}
