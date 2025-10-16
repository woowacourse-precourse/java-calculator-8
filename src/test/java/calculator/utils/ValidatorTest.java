package calculator.utils;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThatCode;

class ValidatorTest {

    @Nested
    @DisplayName("validateInput() 테스트")
    class ValidateInputTest {

        @Test
        @DisplayName("기본 구분자(, 또는 :)가 포함된 경우 통과")
        void validateBaseFormatSuccess() {
            assertThatCode(() -> Validator.validateInput("1,2:3"))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("공백일 경우 통과")
        void validateBlankSuccess() {
            assertThatCode(() -> Validator.validateInput(""))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("기본 구분자가 없는 경우 예외 발생")
        void validateBaseFormatFail() {
            assertThatThrownBy(() -> Validator.validateInput("123"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("잘못된 기본 구분자 형식입니다.");
        }

        @Test
        @DisplayName("커스텀 구분자 형식이 올바른 경우 통과")
        void validateCustomFormatSuccess() {
            String input = "//;\\n1;2;3";
            assertThatCode(() -> Validator.validateInput(input))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("커스텀 구분자 형식이 잘못된 경우 예외 발생")
        void validateCustomFormatFail() {
            String input = "//\\n1;2;3";
            assertThatThrownBy(() -> Validator.validateInput(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("잘못된 커스텀 구분자 형식입니다.");
        }
    }

    @Nested
    @DisplayName("validateToken() 테스트")
    class ValidateTokenTest {

        @Test
        @DisplayName("정상적인 숫자 토큰이면 통과")
        void validToken() {
            assertThatCode(() -> Validator.validateToken("123"))
                    .doesNotThrowAnyException();
        }

        @Test
        @DisplayName("빈 문자열이면 예외 발생")
        void emptyToken() {
            assertThatThrownBy(() -> Validator.validateToken(""))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("잘못된 구분자 형식입니다.");
        }

        @Test
        @DisplayName("소수점이 포함된 경우 예외 발생")
        void decimalNotAllowed() {
            assertThatThrownBy(() -> Validator.validateToken("1.5"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("소수는 허용되지 않습니다.");
        }

        @Test
        @DisplayName("음수 값이면 예외 발생")
        void negativeNumber() {
            assertThatThrownBy(() -> Validator.validateToken("-3"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("음수는 허용되지 않습니다.");
        }

        @Test
        @DisplayName("숫자가 아닌 문자열이면 예외 발생")
        void notANumber() {
            assertThatThrownBy(() -> Validator.validateToken("abc"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("숫자가 아닌 값이 포함되어 있습니다.");
        }
    }
}
