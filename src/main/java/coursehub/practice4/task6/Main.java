package coursehub.practice4.task6;

import coursehub.Course;

public class Main {
    public static Course courseImportParser(String imported)
    {
        try {
            int a = numberImportParser(imported);
            return new Course(a, "Course", 32);
        } catch (Exception e) {
            throw new CourseImportException("Failed to import Course", e);
        }
    }

    public static int numberImportParser(String imported)
    {
        try {
            int number = Integer.parseInt(imported);
            return number;
        } catch (NumberFormatException e) {
            throw e;
        }
    }

    public static void main(String[] args)
    {
        try {
            Course c1 = courseImportParser("1");
            System.out.println(c1);

        } catch (CourseImportException e) {
            System.out.print(
                    "Cought Exception: CourseImportException\n"
                    + "Message: " + e.getMessage() + "\nCause:" + e.getCause() + "\n");
        }

        try {
            Course c2 = courseImportParser("a");
            System.out.println(c2);

        } catch (CourseImportException e) {
            System.out.print(
                    "Cought Exception: CourseImportException\n"
                    + "Message: " + e.getMessage() + "\nCause:" + e.getCause() + "\n");
        }
    }
}
