package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class DelimitersTest {

    @Test
    void validateCustomDelimiters() {
        assertThatThrownBy(() -> new Delimiters("1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("문자가 아닌 숫자는 구분자가 될 수 없습니다");
    }

    @Test
    void defaultDelimiters() {
        Delimiters delimiters = new Delimiters(new String(""));

        assertThat(delimiters.getDelimitersRegex()).isEqualTo("[,:]");
    }

    @Test
    void addCustomDelimiters() {
        Delimiters delimiters1 = new Delimiters("n");
        Delimiters delimiters2 = new Delimiters("nt;");

        assertThat(delimiters1.getDelimitersRegex()).isEqualTo("[,:n]");
        assertThat(delimiters2.getDelimitersRegex()).isEqualTo("[,:nt;]");
    }
}