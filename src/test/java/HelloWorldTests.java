import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.junit.jupiter.api.Assertions.assertEquals;

class HelloWorldTests {

    private final ByteArrayOutputStream outContent = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setUpStreams() {
        System.setOut(new PrintStream(outContent));
    }

    @AfterEach
    void restoreStreams() {
        System.setOut(originalOut);
    }

    @Test
    void testMainOutputWithEmptyArgs() {
        HelloWorld.main(new String[0]);
        assertEquals("Hello, World!" + System.lineSeparator(), outContent.toString());
    }

    @Test
    void testMainOutputWithNullArgs() {
        HelloWorld.main(null);
        assertEquals("Hello, World!" + System.lineSeparator(), outContent.toString());
    }

    @Test
    void testMainOutputWithMultipleArgs() {
        HelloWorld.main(new String[]{"arg1", "arg2"});
        assertEquals("Hello, World!" + System.lineSeparator(), outContent.toString());
    }
}