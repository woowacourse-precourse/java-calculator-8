package calculator.input;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import calculator.constant.ErrorMessage;
import org.junit.jupiter.api.Test;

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

}
