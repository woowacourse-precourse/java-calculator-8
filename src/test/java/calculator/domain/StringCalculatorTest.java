package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorTest {

    @Test
    void add() {
        String userInput = "1,2:3";
        StringCalculator stringCalculator = new StringCalculator();

        assertEquals(6, stringCalculator.add(userInput));
    }

    @Test
    void addFail() {
        String userInput = "1,,2:3";
        StringCalculator stringCalculator = new StringCalculator();

        assertThatThrownBy(() -> stringCalculator.add(userInput))
                .isInstanceOf(IllegalArgumentException.class);
    }
}