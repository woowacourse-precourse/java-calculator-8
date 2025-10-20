package calculator;

import static org.assertj.core.api.Assertions.assertThatCode;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class SeparatorTest {
    @ParameterizedTest
    @ValueSource(chars = {
            '-', '!', '@', 'a', 'b', 'c'
    })
    void 문자로_구분자를_생성할_수_있습니다(char value) {
        // expected
        assertThatCode(() ->Separator.of(value))
                .doesNotThrowAnyException();
    }
}
