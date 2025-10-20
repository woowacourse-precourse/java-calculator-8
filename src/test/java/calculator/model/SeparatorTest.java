package calculator.model;

import static org.assertj.core.api.Assertions.assertThatCode;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class SeparatorTest {
    @ParameterizedTest
    @ValueSource(chars = {
            '-', '!', '@', 'a', 'b', 'c'
    })
    void 문자로_구분자를_생성할_수_있습니다(char value) {
        // expected
        assertThatCode(() -> Separator.of(value))
                .doesNotThrowAnyException();
    }

    @ParameterizedTest
    @ValueSource(chars = {
            '0', '1'
    })
    void 숫자로_구분자는_생성하면_예외가_발생합니다(char value) {
        // expected
        assertThatThrownBy(() -> Separator.of(value))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자는 구분자가 될 수 없습니다.");
    }
}
