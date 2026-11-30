package coursehub.practice4.task10;

import static org.junit.jupiter.api.Assertions.assertEquals;

import coursehub.Course;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

public class CourseCodeTest {
    @ParameterizedTest(name = "[{index}] входной id={0}, ожидаемый id={3}")
    @CsvSource(
            {// Валидные коды -> id сохраняется
             "35, Programming, 324, 35",
             "1, ' Math ', 32, 1",
             "10000000000, Algorithms, 100, 10000000000",

             // Недопустимые коды -> id = 0)
             "0, Databases, 48, 0",
             "-1, Java, 144, 0",
             "-20, Math, 64, 0"})
    void courseConstructIDTest(long inputId, String title, int durationHours, long expectedId)
    {
        Course c = new Course(inputId, title, durationHours);
        assertEquals(expectedId, c.id());
    }
}
