package calculator.input;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatCode;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import calculator.constant.ErrorMessage;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class InputValidatorTest {
    
    @Test
    void 입력이_null일_경우_예외가_발생한다() {
        // Arrange
        String input = null;

        // Act & Assert
        assertThatThrownBy(() -> InputValidator.validateNotNull(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(ErrorMessage.NULL_INPUT);
    }

    @ParameterizedTest
    @ValueSource(strings = {"", "1", "1,2", "1,2,3", "1:2", "1,2:3", "//;\\n1;2;3", "//|\\n4|5|6"})
    void 입력이_null이_아닌_경우_예외가_발생하지_않는다(String input) {
        // Act & Assert
        System.out.println(input);
        assertThatCode(() -> InputValidator.validateNotNull(input))
                .doesNotThrowAnyException();
    }
}
