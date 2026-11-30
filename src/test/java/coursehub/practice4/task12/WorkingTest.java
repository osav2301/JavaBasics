package coursehub.practice4.task12;

import static org.junit.jupiter.api.Assertions.*;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.io.TempDir;

public class WorkingTest {
    class Counter {
        private static int totalCalls = 0;
        private final int id;

        public Counter()
        {
            this.id = totalCalls++;
        }

        public int getId()
        {
            return id;
        }

        public static int getTotalCalls()
        {
            return totalCalls;
        }

        static void reset()
        {
            totalCalls = 0;
        }

        @Override
        public String toString()
        {
            return "Counter{id=" + id + "}";
        }
    }

    @BeforeEach
    void resetState()
    {
        Counter.reset();
    }

    @Test
    void createsFirstCounter()
    {
        Counter c = new Counter();
        assertEquals(0, c.getId());
        assertEquals(1, Counter.getTotalCalls());
    }

    @Test
    void createsTwoCounters()
    {
        Counter a = new Counter();
        Counter b = new Counter();
        assertEquals(0, a.getId());
        assertEquals(1, b.getId());
        assertEquals(2, Counter.getTotalCalls());
    }

    @Test
    void readsConfigFromOwnTempDir(@TempDir Path tmp) throws IOException
    {
        Path cfg = tmp.resolve("config.properties");
        Files.writeString(cfg, "key=value");
        assertTrue(Files.exists(cfg));
    }

    @Test
    void toStringIsDeterministic()
    {
        Counter c = new Counter();
        assertEquals("Counter{id=0}", c.toString());
    }
}
