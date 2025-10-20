package calculator.parser.util;

import calculator.exception.IllegalArgumentExceptionEnum;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;


class TokensToIntConverterTest {

    @Test
    @DisplayName("숫자 토큰들을 정수 리스트로 변환")
    void convert_validTokens() {
        TokensToIntConverter c = new TokensToIntConverter();
        var out = c.covertToInt(List.of("1", "2", "003"));
        assertThat(out).containsExactly(1, 2, 3);
    }

    @Test
    @DisplayName("빈 입력 리스트는 빈 정수 리스트 반환")
    void convert_emptyInputList_returnsEmpty() {
        TokensToIntConverter c = new TokensToIntConverter();
        var out = c.covertToInt(List.of());
        assertThat(out).isEmpty();
    }

    @Test
    @DisplayName("빈 토큰이 포함되면 EMPTY_TOKEN 예외")
    void emptyToken_throws() {
        TokensToIntConverter c = new TokensToIntConverter();
        assertThatThrownBy(() -> c.covertToInt(List.of("1", "", "3")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.EMPTY_TOKEN.getMessage());
    }

    @Test
    @DisplayName("숫자 외 문자가 포함되면 INVALID_CHARACTER 예외")
    void nonDigitToken_throwsInvalidCharacter() {
        TokensToIntConverter c = new TokensToIntConverter();
        assertThatThrownBy(() -> c.covertToInt(List.of("12a")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.INVALID_CHARACTER.getMessage());
    }

    @Test
    @DisplayName("음수 토큰은 '-' 때문에 INVALID_CHARACTER 예외")
    void negativeToken_throwsInvalidCharacter() {
        TokensToIntConverter c = new TokensToIntConverter();
        assertThatThrownBy(() -> c.covertToInt(List.of("-3")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.INVALID_CHARACTER.getMessage());
    }

    @Test
    @DisplayName("정수 최대값 초과 시 OUT_OF_RANGE 예외")
    void overflowPositive_throwsOutOfRange() {
        TokensToIntConverter c = new TokensToIntConverter();
        assertThatThrownBy(() -> c.covertToInt(List.of("2147483648")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.OUT_OF_RANGE.getMessage());
    }

    @Test
    @DisplayName("공백이 포함된 토큰도 INVALID_CHARACTER 예외")
    void whitespaceInToken_throwsInvalidCharacter() {
        TokensToIntConverter c = new TokensToIntConverter();
        assertThatThrownBy(() -> c.covertToInt(List.of("1 2")))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage(IllegalArgumentExceptionEnum.INVALID_CHARACTER.getMessage());
    }
}