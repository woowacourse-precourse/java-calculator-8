package calculator.validation;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class NumberValidatorTest {

    private final NumberValidator validator = new NumberValidator();

    @Test
    @DisplayName("유효한 문자열은 예외를 발생시키지 않는다")
    void 유효한_문자열_테스트() {
        assertThatCode(() -> validator.validate("123"))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("공백이 있는 유효한 문자열은 예외를 발생시키지 않는다")
    void 공백_포함_유효한_문자열_테스트() {
        assertThatCode(() -> validator.validate("  123  "))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("빈 문자열은 예외를 발생시킨다")
    void 빈_문자열_예외_테스트() {
        assertThatThrownBy(() -> validator.validate(""))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 문자열이 비어있습니다");
    }

    @Test
    @DisplayName("공백만 있는 문자열은 예외를 발생시킨다")
    void 공백_문자열_예외_테스트() {
        assertThatThrownBy(() -> validator.validate("   "))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 문자열이 비어있습니다");
    }

    @Test
    @DisplayName("null 문자열은 예외를 발생시킨다")
    void null_문자열_예외_테스트() {
        assertThatThrownBy(() -> validator.validate((String) null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 문자열이 비어있습니다");
    }

    @Test
    @DisplayName("양수는 예외를 발생시키지 않는다")
    void 양수_검증_테스트() {
        assertThatCode(() -> validator.validate(123))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("0은 예외를 발생시키지 않는다")
    void 영_검증_테스트() {
        assertThatCode(() -> validator.validate(0))
                .doesNotThrowAnyException();
    }

    @Test
    @DisplayName("음수는 예외를 발생시킨다")
    void 음수_예외_테스트() {
        assertThatThrownBy(() -> validator.validate(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 입력할 수 없습니다");
    }

    @Test
    @DisplayName("큰 음수는 예외를 발생시킨다")
    void 큰_음수_예외_테스트() {
        assertThatThrownBy(() -> validator.validate(-999))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 입력할 수 없습니다")
                .hasMessageContaining("-999");
    }

    @Test
    @DisplayName("큰 양수는 예외를 발생시키지 않는다")
    void 큰_양수_검증_테스트() {
        assertThatCode(() -> validator.validate(999999))
                .doesNotThrowAnyException();
    }
}
