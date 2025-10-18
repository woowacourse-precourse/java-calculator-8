package calculator.domain;

import static calculator.constant.ErrorMessage.POSITIVE_NUMBER_ONLY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NumbersTest {

    @Nested
    class Sum {

        @Test
        void 양수_정수와_소수의_합을_구한다() {
            // Arrange
            String[] tokens = {"1", "2.5", "3"};

            // Act
            Numbers numbers = Numbers.of(tokens);
            double result = numbers.sum();

            // Assert
            assertThat(result).isEqualTo(6.5);
        }

        @Test
        void 빈배열이면_0을_반환한다() {
            // Arrange
            String[] tokens = {};

            // Act
            Numbers numbers = Numbers.of(tokens);
            double result = numbers.sum();

            // Assert
            assertThat(result).isEqualTo(0.0);
        }
    }

    @Nested
    class Validation {

        @Test
        void 모두_양수면_생성에_성공한다() {
            // Arrange
            String[] tokens = {"1", "2.3", "4"};

            // Act & Assert
            assertThatCode(() -> Numbers.of(tokens)).doesNotThrowAnyException();
        }

        @ParameterizedTest
        @ValueSource(strings = {"-1", "0", "abc", ""})
        void 음수_또는_0_또는_숫자아님이_포함되면_예외가_발생한다(String badToken) {
            // Arrange
            String[] tokens = {"1", badToken, "2"};

            // Act & Assert
            assertThatThrownBy(() -> Numbers.of(tokens))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(POSITIVE_NUMBER_ONLY);
        }
    }
}
