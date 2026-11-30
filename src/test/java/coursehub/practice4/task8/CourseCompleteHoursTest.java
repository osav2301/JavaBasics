package coursehub.practice4.task8;

import static org.junit.jupiter.api.Assertions.*;

import coursehub.Course;
import org.junit.jupiter.api.Test;

public class CourseCompleteHoursTest {
    @Test
    void completeHoursNormal()
    {
        Course c = new Course(2, "Math", 32); // arrange
        c.completeHours(16);                  // act
        assertEquals(c.completedHours(), 16); // assert
        assertEquals(c.remainingHours(), 16); // assert
    }

    @Test
    void completeZeroHours()
    {
        Course c = new Course(2, "Math", 32); // arrange
        c.completeHours(0);                   // act
        assertEquals(c.completedHours(), 0);  // assert
        assertEquals(c.remainingHours(), 32); // assert
    }

    @Test
    void completeNegativeHours()
    {
        Course c = new Course(2, "Math", 32); // arrange
        c.completeHours(-1);                  // act
        assertEquals(c.completedHours(), 0);  // assert
        assertEquals(c.remainingHours(), 32); // assert
    }

    @Test
    void completeMoreThanDurationHours()
    {
        Course c = new Course(2, "Math", 32); // arrange
        c.completeHours(33);                  // act
        assertEquals(c.completedHours(), 0);  // assert
        assertEquals(c.remainingHours(), 32); // assert
    }

    @Test
    void completeDurationHours()
    {
        Course c = new Course(2, "Math", 32); // arrange
        c.completeHours(32);                  // act
        assertEquals(c.completedHours(), 32); // assert
        assertEquals(c.remainingHours(), 0);  // assert
    }
}
