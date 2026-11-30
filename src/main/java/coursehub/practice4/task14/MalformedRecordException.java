package coursehub.practice4.task14;

public class MalformedRecordException extends Exception {
    private final int recordIndex;

    public MalformedRecordException(int recordIndex, String message)
    {
        super(message);
        this.recordIndex = recordIndex;
    }

    public int getRecordIndex()
    {
        return recordIndex;
    }
}
