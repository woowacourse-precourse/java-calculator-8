package calculator.validation;

import calculator.exception.ErrorMessage;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.ValueSource;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class NumberValidatorTest {

    @Nested
    @DisplayName("커스텀 구분자에 대한 테스트")
    class ValidateCustomInput {

        @ParameterizedTest(name = "정상 : \"{0}\"")
        @ValueSource(strings = {
                "//;\n1;2;3", "//|\n4|5|6", "//*\n7*8*9", "//abc\n1abc2abc3"
        })
        void ok(String input) {
            assertThatCode(() -> NumberValidator.validateCustomInput(input))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest(name = "개행 누락 : \"{0}\" → INVALID_FORMAT")
        @ValueSource(strings = {
                "//;1;2;3", "//|1|2|3", "//abc1abc2abc3"
        })
        void notContainNewline(String input) {
            assertThatThrownBy(() -> NumberValidator.validateCustomInput(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_FORMAT.errorMessage());
        }

        @Test
        @DisplayName("컷스텀 구분자가 빈 경우 → INVALID_FORMAT")
        void emptyDelimiter() {
            String input = "//\n1,2,3";
            assertThatThrownBy(() -> NumberValidator.validateCustomInput(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_FORMAT.errorMessage());
        }

        @ParameterizedTest(name = "숫자로 시작하는 구분자 : \"{0}\" → INVALID_FORMAT")
        @ValueSource(strings = {
                "//1\n11111",
                "//9abc\n19abc29abc3",
        })
        void startDigitDelimiter(String input) {
            assertThatThrownBy(() -> NumberValidator.validateCustomInput(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_FORMAT.errorMessage());
        }
    }

    @Nested
    @DisplayName("구분자로 나누어진 숫자에 대한 테스트")
    class ValidateNumberToken {

        @ParameterizedTest(name = "정상 숫자 토큰: \"{0}\"")
        @ValueSource(strings = {"0", "1", "10", "999", "003"})
        void ok(String token) {
            assertThatCode(() -> NumberValidator.validateNumberToken(token))
                    .doesNotThrowAnyException();
        }

        @ParameterizedTest(name = "빈/널 토큰 → INVALID_FORMAT: {0}")
        @NullAndEmptySource
        void emptyOrNull(String token) {
            assertThatThrownBy(() -> NumberValidator.validateNumberToken(token))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_FORMAT.errorMessage());
        }

        @ParameterizedTest(name = "음수 → NEGATIVE_NOT_ALLOWED: \"{0}\"")
        @ValueSource(strings = {"-1", "-123"})
        void negative(String token) {
            assertThatThrownBy(() -> NumberValidator.validateNumberToken(token))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.NEGATIVE_NOT_ALLOWED.errorMessage());
        }

        @ParameterizedTest(name = "숫자 아님 → INVALID_FORMAT: \"{0}\"")
        @ValueSource(strings = {"a", "1a", "a1", " ", "\t", "1 2", "3.14", "+1"})
        void notNumber(String token) {
            assertThatThrownBy(() -> NumberValidator.validateNumberToken(token))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(ErrorMessage.INVALID_FORMAT.errorMessage());
        }
    }
}