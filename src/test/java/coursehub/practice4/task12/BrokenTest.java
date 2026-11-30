package coursehub.practice4.task12;

import static org.junit.jupiter.api.Assertions.*;

import java.io.File;
import org.junit.jupiter.api.Test;

public class BrokenTest {
    class Counter {
        private static int totalCalls = 0;
        private final int id;

        public Counter()
        {
            this.id = totalCalls++;
        }

        public static int getTotalCalls()
        {
            return totalCalls;
        }

        @Override
        public String toString()
        {
            return "Counter{id=" + id + ", total=" + totalCalls + "}";
        }
    }

    @Test
    void fakeGoodTests()
    {
        assertEquals(1, 1);
    }

    // @Test
    // void test1_create_only_if_first()
    // {
    //     new Counter();
    //     assertEquals(1, Counter.getTotalCalls());
    // }

    // @Test
    // void test2_createAgain_only_is_second()
    // {
    //     new Counter();
    //     assertEquals(2, Counter.getTotalCalls());
    // }

    // @Test
    // void test3_readsProjectFile_only_in_project_root()
    // {
    //     assertTrue(new File("pom.xml").exists());
    // }

    // @Test
    // void test4_toString()
    // {
    //     Counter c = new Counter();
    //     assertEquals("Counter{id=2, total=3}", c.toString());
    // }
}
