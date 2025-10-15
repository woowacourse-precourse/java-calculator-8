package calculator.userInterface;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayInputStream;
import java.io.InputStream;
import java.nio.charset.StandardCharsets;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.Test;

class InterfaceTest {

    private final InputStream originalSystemIn = System.in;


    @AfterEach
    void tearDown() {
        System.setIn(originalSystemIn);
    }

    @Test
    void input_문자열_입력_테스트() {
        // given
        String testInput = "1,2,3";
        System.setIn(
                new ByteArrayInputStream(
                        testInput.getBytes(StandardCharsets.UTF_8)
                )
        );

        // when
        String result = Interface.input();

        // then
        assertThat(result).isEqualTo(testInput);
    }

    @Test
    void input_빈_문자열_입력_테스트() {
        // given
        String testInput = System.lineSeparator();
        System.setIn(
                new ByteArrayInputStream(
                        testInput.getBytes(StandardCharsets.UTF_8)
                )
        );

        // when
        String result = Interface.input();

        // then
        assertThat(result).isEqualTo("0");
    }
}