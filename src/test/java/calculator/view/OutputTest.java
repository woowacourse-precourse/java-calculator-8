package calculator.view;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;

import static org.assertj.core.api.Assertions.*;

public class OutputTest
{

    private Output output;
    private ByteArrayOutputStream outputStream;
    private PrintStream originalOut;

    @BeforeEach
    void setUp()
    {
        output = new Output();
        outputStream = new ByteArrayOutputStream();
        originalOut = System.out;
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void restoreSystemOut()
    {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("초기 입력 요구 메시지")
    void 초기_입력_요구_메시지()
    {
        output.init();
        String result = outputStream.toString().trim();
        assertThat(result).isEqualTo(Message.INIT.getMessage());
    }

    @Test
    @DisplayName("결과 출력")
    void 결과_출력()
    {
        int param = 6;

        output.printResult(param);
        String result = outputStream.toString().trim();
        String expected = Message.RESULT.getMessage() + Message.COLONS.getMessage() + param;
        assertThat(result).isEqualTo(expected);
    }

}
