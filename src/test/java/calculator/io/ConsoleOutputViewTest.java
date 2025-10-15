package calculator.io;

import static org.junit.jupiter.api.Assertions.assertTrue;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class ConsoleOutputViewTest {

    private final PrintStream originalOut = System.out;
    private ByteArrayOutputStream out;

    @BeforeEach
    void setUp() {
        out = new ByteArrayOutputStream();
        System.setOut(new PrintStream(out));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    void println_printsPromptToStdout() {
        OutputView view = new ConsoleOutputView();
        String prompt = "덧셈할 문자열을 입력해 주세요.";

        view.println(prompt);

        String stdout = out.toString(StandardCharsets.UTF_8);
        assertTrue(stdout.contains(prompt));
    }
}
