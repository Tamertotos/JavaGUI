import org.junit.jupiter.api.*;

import java.time.Duration;
import java.util.concurrent.TimeUnit;

import static org.junit.jupiter.api.Assertions.*;

public class ArrayTest {
    int[] arr1 = Main.generateTestArray();

    @Test
    @DisplayName("Generate array method test")
    public void simpleTest(){
        assertAll("There exists non-equal arrays",
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray())
        );
    }

    @RepeatedTest(10)
    @DisplayName("Repeated generate array method test")
    public void simpleTestR(){
        assertAll("There exists non-equal arrays",
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray())
        );
    }

    @Test
    public void manualPerfTest(){
        assertTimeoutPreemptively(Duration.ofSeconds(5), () -> Main.bogoSort(Main.generateTestArray()));

//        double start = System.nanoTime();
//        Main.bogoSort(arr1);
//        double end = System.nanoTime();
//        System.out.println(end-start);
    }

    @RepeatedTest(10)
    @Tag("performance")
    public void autoPerfTest(){
        assertAll("There exists non-equal arrays",
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray()),
                () -> assertArrayEquals(arr1, Main.generateTestArray())
        );
    }

    @Test
    @Timeout(value = 1, unit = TimeUnit.SECONDS)
    public void finalTest(){
        simpleTest();
        simpleTestR();
        //manualPerfTest sorts the attribute array, or if we create array on the run it would still take longer than a second.
        //manualPerfTest();
        autoPerfTest();
    }
}
