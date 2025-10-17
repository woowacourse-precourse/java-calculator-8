package calculator.validate;

import static org.assertj.core.api.Assertions.assertThat;

import org.junit.jupiter.api.Test;

class InputValidateTest {
    @Test
    void isUserDefineSeparate() {
        assertThat(InputValidate.isUserDefineSeparate("//.\n")).isEqualTo(false);
        assertThat(InputValidate.isUserDefineSeparate("//3\n")).isEqualTo(false);
        assertThat(InputValidate.isUserDefineSeparate("//@#\n")).isEqualTo(false);
        assertThat(InputValidate.isUserDefineSeparate("// \n")).isEqualTo(true);
        assertThat(InputValidate.isUserDefineSeparate("//;\n")).isEqualTo(true);
    }
}