package coursehub.practice4.task15;

import coursehub.practice3.task15.*;

public interface CourseRepository {
    LimitedCourse findLimitedById(long id) throws java.io.IOException;
}
