package calculator.service;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputValidatorTest {

    private final InputValidator validator = new InputValidator();

    @Test
    @DisplayName("빈 문자열 입력 시 예외 발생")
    void emptyInputThrowsException() {
        assertThatThrownBy(() -> validator.validate(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력이 비어 있습니다.");
    }

    @Test
    @DisplayName("//로 시작하지만 \\n이 없으면 예외 발생")
    void customDelimiterWithoutLineBreakThrowsException() {
        String input = "//;1;2;3";
        assertThatThrownBy(() -> validator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("잘못된 형식의 입력");
    }

    @Test
    @DisplayName("//로 시작하지만 \\n이 끝에 위치하면 예외 발생")
    void customDelimiterEndingWithLineBreakThrowsException() {
        String input = "//;\n";
        assertThatThrownBy(() -> validator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("잘못된 형식의 입력");
    }

    @Test
    @DisplayName("숫자, 쉼표, 콜론 외 문자가 포함되면 예외 발생")
    void invalidCharacterThrowsException() {
        String input = "1,2:a#3";
        assertThatThrownBy(() -> validator.validate(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자, 쉼표(,), 콜론(:)만 입력 가능합니다.");
    }

    @Test
    @DisplayName("정상 입력(쉼표, 콜론)인 경우 예외 발생하지 않음")
    void validDefaultDelimiterPasses() {
        validator.validate("1,2:3");
    }

    @Test
    @DisplayName("//와 \\n이 올바르게 포함된 입력은 통과")
    void validCustomDelimiterPasses() {
        validator.validate("//;\n1;2;3");
    }
}
