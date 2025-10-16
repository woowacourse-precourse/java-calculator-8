package calculator.validator;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class InputValidatorTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "1",
            "1,2:3",
            "//;\\n1;2;3"
    })
    void validInputTest(String input) {
        assertThatCode(() -> InputValidator.validateInput(input)).doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",
            "//\\n123",
            "//;\\n"
    })
    void invalidInputTest(String input) {
        assertThatThrownBy(() -> InputValidator.validateInput(input))
                .isExactlyInstanceOf(IllegalArgumentException.class);
    }
}