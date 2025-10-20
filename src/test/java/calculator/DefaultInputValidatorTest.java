package calculator;

import calculator.validator.DefaultInputValidator;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

public class DefaultInputValidatorTest {
    @Test
    void 입력_null이면_예외() {
        var validator = new DefaultInputValidator();
        assertThatThrownBy(() -> validator.validate(null))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("입력이 null입니다.");
    }
}
