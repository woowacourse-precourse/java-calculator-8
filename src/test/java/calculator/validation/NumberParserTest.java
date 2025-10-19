package calculator.validation;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NumberParserTest {

    private NumberValidator validator;
    private NumberParser numberParser;

    @BeforeEach
    void setup() {
        validator = new NumberValidator();
        numberParser = new NumberParser(validator);
    }

    @Test
    @DisplayName("양수 문자열을 정수로 변환한다")
    void 양수_변환_테스트() {
        int result = numberParser.parse("123");

        assertThat(result).isEqualTo(123);
    }

    @Test
    @DisplayName("0을 정수로 변환한다")
    void 영_변환_테스트() {
        int result = numberParser.parse("0");

        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("공백이 포함된 숫자 문자열을 변환한다")
    void 공백_포함_변환_테스트() {
        int result = numberParser.parse("  123  ");

        assertThat(result).isEqualTo(123);
    }

    @Test
    @DisplayName("음수 문자열을 변환하면 예외를 발생시킨다")
    void 음수_예외_테스트() {
        assertThatThrownBy(() -> numberParser.parse("-1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 입력할 수 없습니다");
    }

    @Test
    @DisplayName("빈 문자열을 변환하면 예외를 발생시킨다")
    void 빈_문자열_예외_테스트() {
        assertThatThrownBy(() -> numberParser.parse(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 문자열이 비어있습니다");
    }

    @Test
    @DisplayName("공백만 있는 문자열을 변환하면 예외를 발생시킨다")
    void 공백_문자열_예외_테스트() {
        assertThatThrownBy(() -> numberParser.parse("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 문자열이 비어있습니다");
    }

    @Test
    @DisplayName("null을 변환하면 예외를 발생시킨다")
    void null_예외_테스트() {
        assertThatThrownBy(() -> numberParser.parse(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 문자열이 비어있습니다");
    }

    @Test
    @DisplayName("유효하지 않은 문자가 포함된 문자열을 변환하면 예외를 발생시킨다")
    void 유효하지_않은_문자_예외_테스트() {
        assertThatThrownBy(() -> numberParser.parse("abc"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("유효하지 않은 숫자입니다");
    }

    @Test
    @DisplayName("숫자와 문자가 혼합된 문자열을 변환하면 예외를 발생시킨다")
    void 혼합_문자열_예외_테스트() {
        assertThatThrownBy(() -> numberParser.parse("12a34"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("유효하지 않은 숫자입니다");
    }

    @Test
    @DisplayName("큰 양수를 변환한다")
    void 큰_양수_변환_테스트() {
        int result = numberParser.parse("999999");

        assertThat(result).isEqualTo(999999);
    }

    @Test
    @DisplayName("특수문자가 포함된 문자열을 변환하면 예외를 발생시킨다")
    void 특수문자_예외_테스트() {
        assertThatThrownBy(() -> numberParser.parse("12@34"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("유효하지 않은 숫자입니다");
    }
}
