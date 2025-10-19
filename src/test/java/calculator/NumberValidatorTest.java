package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;

class NumberValidatorTest {

    private NumberValidator validator;

    @BeforeEach
    void setUp() {
        validator = new NumberValidator();
    }

    @Test
    @DisplayName("양수는 검증을 통과한다")
    void 양수는_검증을_통과한다() {
        assertDoesNotThrow(() -> validator.validate(5));
    }

    @Test
    @DisplayName("0은 검증을 통과한다")
    void 영은_검증을_통과한다() {
        assertDoesNotThrow(() -> validator.validate(0));
    }

    @Test
    @DisplayName("음수는 예외를 발생시킨다")
    void 음수는_예외를_발생시킨다() {
        assertThatThrownBy(() -> validator.validate(-1))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 입력할 수 없습니다");
    }
}
