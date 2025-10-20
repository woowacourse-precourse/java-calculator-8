package calculator.validate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputValidateTest {
    private final InputValidate validator = new InputValidate();

    @Test
    void validDefaultForm() {
        assertThat(validator.isDefaultForm("1,2:3")).isTrue();
    }

    @Test
    void validCustomForm() {
        assertThat(validator.isCustomForm("//;\\n1;2;3")).isTrue();
        assertThat(validator.isCustomForm("//;\\n")).isTrue();
    }

    @Test
    @DisplayName("기본 구분자가 잘못되면 IllegalArgumentException 발생")
    void invalidDefaultForm() {
        assertThatThrownBy(() -> validator.isDefaultForm("1;2;3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자를 확인해 주세요.");
    }


    @Test
    @DisplayName("커스텀 구분자 내용이 올바르지 않으면 예외 발생")
    void invalidCustomForm() {
        String input = "//;\\n1,2,3";

        assertThatThrownBy(() -> validator.isCustomForm(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("커스텀 구분자를 확인해 주세요");
    }
}
