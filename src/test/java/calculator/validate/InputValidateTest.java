package calculator.validate;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class InputValidateTest {
    @Test
    void isDefaultForm() {
        assertThat(InputValidate.isDefaultForm("")).isEqualTo(true);
        assertThat(InputValidate.isDefaultForm(",,,,,")).isEqualTo(true);
        assertThat(InputValidate.isDefaultForm("1.1:")).isEqualTo(true);
        assertThat(InputValidate.isDefaultForm("1,2:3")).isEqualTo(true);

        assertThatThrownBy(() -> InputValidate.isDefaultForm("aaa"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력형식을 확인해주세요");
        assertThatThrownBy(() -> InputValidate.isDefaultForm("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("입력형식을 확인해주세요");
    }

    @Test
    void startCustomForm() {
        assertThat(InputValidate.startCustomForm("// \n 123")).isEqualTo(true);

        assertThatThrownBy(() -> InputValidate.startCustomForm("//.\n"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자 정의가 잘못 되었습니다.");
        assertThatThrownBy(() -> InputValidate.startCustomForm("//#$\n"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자 정의가 잘못 되었습니다.");
        assertThatThrownBy(() -> InputValidate.startCustomForm("//3\n"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessage("구분자 정의가 잘못 되었습니다.");
    }

    @Test
    void checkSeparator() {
        assertThat(InputValidate.checkSeparator("1;2;3", ";")).isEqualTo(true);
        assertThat(InputValidate.checkSeparator("1 2 ", " ")).isEqualTo(true);
    }
}
