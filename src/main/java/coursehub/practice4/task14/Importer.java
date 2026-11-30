package coursehub.practice4.task14;

import java.io.IOException;
import java.util.ArrayList;
import java.util.List;

public class Importer {
    public void importAll(Reader reader, List<Record> target)
            throws MalformedRecordException, IOException
    {
        List<Record> buffer = new ArrayList<>();
        try (reader) {
            Record r;
            while ((r = reader.readNext()) != null) {
                buffer.add(r);
            }
        }
        target.addAll(buffer);
    }
}
