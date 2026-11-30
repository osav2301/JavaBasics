package coursehub.practice4.task15;

import coursehub.practice3.task15.*;

public interface StudentRepository {
    Student findById(long id) throws java.io.IOException;
    void saveAll(java.util.List<Student> students) throws java.io.IOException;
}
