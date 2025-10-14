package io;

import calculator.DigitSum;
import calculator.StringCalculator;
import java.io.ByteArrayInputStream;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class ConsoleInputHandlerTest {

    @Test
    void getInput() throws Exception {
        //given
        String input = "1,2,3";
        ByteArrayInputStream inputStream = new ByteArrayInputStream(input.getBytes());
        System.setIn(inputStream);
        DigitSum digitSum = new StringCalculator();
        ConsoleInputHandler handler = new ConsoleInputHandler(digitSum);

        //when
        String result = handler.getInput();

        //then
        Assertions.assertThat(result).isEqualTo("6");
    }

}