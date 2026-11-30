package coursehub.practice4.task6;

public class CourseImportException extends RuntimeException {
    public CourseImportException(String message)
    {
        super(message);
    }

    public CourseImportException(String message, Throwable cause)
    {
        super(message, cause);
    }

    @Override
    public String toString()
    {
        return "msg: " + getMessage() + "; cause: " + getCause().toString();
    }
}
