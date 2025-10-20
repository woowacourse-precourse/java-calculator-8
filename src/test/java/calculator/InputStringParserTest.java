package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import org.junit.jupiter.api.Test;

class InputStringParserTest {

    @Test
    void parse메서드는_올바른_입력이_주어지면_PositiveNumbers를_올바로_파싱한다() {

        InputStringParser inputStringParser = new InputStringParser();
        PositiveNumbers parsed = inputStringParser.parse("1:2");
        List<String> parsedList = parsed.getValues();

        assertEquals(parsedList.get(0), "1");
        assertEquals(parsedList.get(1), "2");

        parsed = inputStringParser.parse("123456789");
        parsedList = parsed.getValues();
        assertEquals(parsedList.get(0), "123456789");

        parsed = inputStringParser.parse("");
        parsedList = parsed.getValues();
        assertEquals(parsedList.get(0), "0");

        parsed = inputStringParser.parse("//@\\n24@53,156:661");
        parsedList = parsed.getValues();
        assertEquals(parsedList.get(0), "24");
        assertEquals(parsedList.get(1), "53");
        assertEquals(parsedList.get(2), "156");
        assertEquals(parsedList.get(3), "661");
    }

    @Test
    void parse메서드는_잘못된_입력이_주어지면_IllegalArgumentException을_던진다() {

        InputStringParser inputStringParser = new InputStringParser();

        assertThrows(IllegalArgumentException.class, () -> {
            inputStringParser.parse("-12");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            inputStringParser.parse("//!!\\n1!!2!!3");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            inputStringParser.parse("//@\\n2@:");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            inputStringParser.parse("\\n22:13");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            inputStringParser.parse("//!n12!3:4");
        });

        assertThrows(IllegalArgumentException.class, () -> {
            inputStringParser.parse("//3\\n43434");
        });
    }
}