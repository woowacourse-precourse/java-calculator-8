package calculator;

import static org.junit.jupiter.api.Assertions.assertThrows;

import org.junit.jupiter.api.Test;

class ParsedInputValidatorTest {

    @Test
    void 파싱된_문자열에_숫자외에_다른문자가_포함되면_IllegalArgumentException을_던진다() {

        ParsedInputValidator parsedInputValidator = new ParsedInputValidator();

        String[] parsedInput = {"12a3", "456", "7890"};
        assertThrows(IllegalArgumentException.class, () -> {
            parsedInputValidator.validateOnlyDigit(parsedInput);
        });

        String[] parsedInput2 = {"-123", "456", "7890"};
        assertThrows(IllegalArgumentException.class, () -> {
            parsedInputValidator.validateOnlyDigit(parsedInput2);
        });
    }
}
