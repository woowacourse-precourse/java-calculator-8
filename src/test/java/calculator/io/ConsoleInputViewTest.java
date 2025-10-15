package calculator.io;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.io.ByteArrayInputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class ConsoleInputViewTest {
    private final java.io.InputStream originalIn = System.in;

    @AfterEach
    void tearDown() {
        System.setIn(originalIn);
    }

    @Test
    void readLine_readsOneLineFromStdIn_withoutTrimming() {
        String input = "   1,2:3   \n";
        System.setIn(new ByteArrayInputStream(input.getBytes(StandardCharsets.UTF_8)));

        InputView view = new ConsoleInputView();
        String line = view.readLine();

        assertEquals("   1,2:3   ", line);
    }
}