package calculator.domain.delimiter;

import static calculator.constant.ErrorMessage.DELIMITER_CANNOT_BE_NUMBER;
import static calculator.constant.ErrorMessage.INVALID_DELIMITER_LENGTH;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import calculator.domain.delimiter.Delimiter;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class DelimiterTest {
    
    @Test
    void 커스텀_구분자가_비어_있으면_예외가_발생한다() {
        // Arrange
        String delimiter = "";

        // Act & Assert
        assertThatThrownBy(() -> new Delimiter(delimiter))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_DELIMITER_LENGTH);
    }

    @ParameterizedTest
    @ValueSource(strings = {";;", "one", "**", "  ", "가나"})
    void 커스텀_구분자가_두_글자_이상이면_예외가_발생한다(String input) {
        // Act & Assert
        assertThatThrownBy(() -> new Delimiter(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(INVALID_DELIMITER_LENGTH);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1", "2", "3", "4", "5", "10", "1.5", "1.89", "3.14"})
    void 커스텀_구분자가_숫자인_경우_예외가_발생한다(String input) {
        // Act & Assert
        assertThatThrownBy(() -> new Delimiter(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(DELIMITER_CANNOT_BE_NUMBER);
    }
}
