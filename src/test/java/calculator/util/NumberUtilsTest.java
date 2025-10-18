package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

public class NumberUtilsTest {

    @Nested
    class NumberCheck {

        @ParameterizedTest
        @ValueSource(strings = {"1", "2", "3", "10", "3.14", "2.333", "-10.0", "0"})
        void 숫자이면_true를_반환한다(String input) {
            // Act
            boolean result = NumberUtils.isNumber(input);

            // Assert
            assertThat(result).isTrue();
        }

        @ParameterizedTest
        @ValueSource(strings = {"", " ", "abc", "--1", "1..2"})
        void 숫자가_아니면_false를_반환한다(String input) {
            // Act
            boolean result = NumberUtils.isNumber(input);

            // Assert
            assertThat(result).isFalse();
        }
    }

    @Nested
    class PositiveCheck {

        @ParameterizedTest
        @ValueSource(strings = {"1", "2", "3", "4", "2.999"})
        void 양수면_true를_반환한다(String input){
            // Act
            boolean result = NumberUtils.isPositive(input);

            // Assert
            assertThat(result).isTrue();
        }

        @ParameterizedTest
        @ValueSource(strings = {"-1", "-10.123", "-3.15", "0", "0.0"})
        void 음수나_0이면_false를_반환한다(String input) {
            // Act
            boolean result = NumberUtils.isPositive(input);

            // Assert
            assertThat(result).isFalse();
        }
    }
}
