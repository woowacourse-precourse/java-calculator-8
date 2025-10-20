package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.*;

class StringParserTest {

    @Test
    void parse() {
        String userInput1 = "1,2:3";
        String userInput2 = "//t\\n1,2t3";

        StringParser stringParser = new StringParser();

        ExtractedNumbers extractedNumbers1 = stringParser.parse(userInput1);
        ExtractedNumbers extractedNumbers2 = stringParser.parse(userInput2);

        ExtractedNumbers expectedNumbers = new ExtractedNumbers(List.of(1, 2, 3));

        assertEquals(expectedNumbers, extractedNumbers1);
        assertEquals(expectedNumbers, extractedNumbers2);
    }

    @Test
    void parseEmptyString() {
        String userInput = "";

        StringParser stringParser = new StringParser();

        ExtractedNumbers extractedNumbers = stringParser.parse(userInput);

        ExtractedNumbers expectedNumbers = new ExtractedNumbers(List.of(0));

        assertEquals(expectedNumbers, extractedNumbers);
    }

    @Test
    void parseNonNumeric() {
        String userInput = "1,t:3";

        StringParser stringParser = new StringParser();

        assertThatThrownBy(() -> stringParser.parse(userInput))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자가 아닌 문자가 남았습니다");
    }
}