package calculator;

import camp.nextstep.edu.missionutils.Console;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

import java.io.ByteArrayInputStream;
import java.io.InputStream;

import static org.assertj.core.api.Assertions.assertThat;

public class InputTest {
    private final InputStream standardIn = System.in;
    private final Input inputTest = new Input();

    @AfterEach
    void tearDown() {
        System.setIn(standardIn);
        Console.close();
    }

    private void setTestInput(String s) {
        InputStream testIn = new ByteArrayInputStream(s.getBytes(StandardCharsets.UTF_8));
        System.setIn(testIn);
    }

    @Test
    void 입력_기능_테스트() {
        String input = "1,2:3";
        setTestInput(input);

        String result = inputTest.readInput();
        assertThat(result).isEqualTo(input);
    }

    @Test
    void 구분자를_포함한_문자열_입력_테스트() {
        String input = "//@\\n1,2:3";
        setTestInput(input);

        String result = inputTest.readInput();
        assertThat(result).isEqualTo(input);
    }
}
