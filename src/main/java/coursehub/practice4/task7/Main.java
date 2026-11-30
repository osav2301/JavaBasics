package coursehub.practice4.task7;

import coursehub.Course;
import java.util.List;
import java.util.Optional;

public class Main {
    public static Optional<Course> findCourse(List<Course> courses, long id)
    {
        return courses.stream().filter(c -> c.id() == id).findFirst();
    }

    public static int calculatePrice(Course course)
    {
        if (course == null) {
            throw new NullPointerException(
                    "NullPointerException in calculatePrice: course cannot be null");
        }
        return 215 * course.durationHours();
    }

    public static void main(String[] args)
    {
        List<Course> courses = List.of(
                new Course(1, "Math", 32),
                new Course(2, "Programming", 32),
                new Course(3, "CyberSecurity", 64));

        System.out.println(findCourse(courses, 2));
        System.out.println(findCourse(courses, -3));
        System.out.println(findCourse(courses, 4));

        System.out.println("Price of selected course = " + calculatePrice(courses.getLast()));
        try {
            System.out.println("Price of selected course = " + calculatePrice(null));
        } catch (NullPointerException e) {
            System.out.println(e.getMessage());
        }
    }
}
