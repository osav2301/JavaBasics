package coursehub.practice4.task11;

import static org.junit.jupiter.api.Assertions.*;

import coursehub.Course;
import org.junit.jupiter.api.Test;

public class CourseComleteHoursThrowsTest {
    @Test
    void completeHoursNormal()
    {
        Course c = new Course(2, "Math", 32); // arrange
        c.completeHoursThrows(16);            // act
        assertEquals(c.completedHours(), 16); // assert
        assertEquals(c.remainingHours(), 16); // assert
    }

    @Test
    void completeZeroHours()
    {
        Course c = new Course(2, "Math", 32); // arrange
        c.completeHoursThrows(0);             // act
        assertEquals(c.completedHours(), 0);  // assert
        assertEquals(c.remainingHours(), 32); // assert
    }

    @Test
    void completeNegativeHours()
    {
        Course c = new Course(2, "Math", 32); // arrange
                                              // clang-format off
        assertThrows(
                IllegalArgumentException.class,
                () -> c.completeHoursThrows(-3),
                "IllegalArgumentException at completeHoursThrows: hours not in 0 < hours < "
                        + "remainingHours");  // act
                                              // clang-format on
        assertEquals(c.completedHours(), 0);  // assert
        assertEquals(c.remainingHours(), 32); // assert
    }

    @Test
    void completeMoreThanDurationHours()
    {
        Course c = new Course(2, "Math", 32); // arrange
                                              // clang-format off
        assertThrows(
                IllegalArgumentException.class,
                () -> c.completeHoursThrows(35),
                "IllegalArgumentException at completeHoursThrows: hours not in 0 < hours < "
                        + "remainingHours");  // act
                                              // clang-format on
        assertEquals(c.completedHours(), 0);  // assert
        assertEquals(c.remainingHours(), 32); // assert
    }

    @Test
    void completeDurationHours()
    {
        Course c = new Course(2, "Math", 32); // arrange
                                              // clang-format off
        assertThrows(
                IllegalArgumentException.class,
                () -> c.completeHoursThrows(35),
                "IllegalArgumentException at completeHoursThrows: hours not in 0 < hours < "
                        + "remainingHours");  // act
                                              // clang-format on
        assertEquals(c.completedHours(), 0);  // assert
        assertEquals(c.remainingHours(), 32); // assert
    }
}
