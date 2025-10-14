package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.Test;

class DelimitersTest {

    @Test
    void 커스텀_구분자가_있을_시_true를_반환한다() {
        // given
        String input = "//;\\n1";
        Delimiters delimiters = new Delimiters();

        // when
        boolean result = delimiters.isHaveCustomDelimiter(input);

        // then
        assertThat(result).isTrue();
    }

    @Test
    void 커스텀_구분자가_공백일_시_예외가_발생한다() {
        // given
        String input = "//\n1";
        Delimiters delimiters = new Delimiters();

        // then
        assertThatThrownBy(() -> delimiters.isHaveCustomDelimiter(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("잘못된 커스텀 구분자 입니다.");
    }

    @Test
    void 커스텀_구분자의_길이가_2_이상일_시_예외가_발생한다() {
        // given
        String input = "//;;\n1";
        Delimiters delimiters = new Delimiters();

        // then
        assertThatThrownBy(() -> delimiters.isHaveCustomDelimiter(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("잘못된 커스텀 구분자 입니다.");
    }

    @Test
    void 기본_구분자만_있을때_생성되는_구분자를_검증한다() {
        // given
        Delimiters delimiters = new Delimiters();

        // when
        String separator = delimiters.buildSeparator();

        // then
        assertThat(separator).isEqualTo("[:,]");
    }

    @Test
    void 커스텀_구분자도_있을때_생성되는_구분자를_검증한다() {
        // given
        Delimiters delimiters = new Delimiters();
        delimiters.addCustomDelimiter(";");

        // when
        String separator = delimiters.buildSeparator();

        // then
        assertThat(separator).isEqualTo("[:,;]");
    }

    @Test
    void 기본_생성자만_있을때_커스텀_생성자_리스트는_비어있다() {
        // given
        Delimiters delimiters = new Delimiters();

        // when
        boolean result = delimiters.isHaveCustomerDelimiter();

        // then
        assertThat(result).isFalse();
    }

    @Test
    void 커스텀_생성자가_있을때_커스텀_생성자_리스트는_비어있지_않다() {
        // given
        Delimiters delimiters = new Delimiters();
        delimiters.addCustomDelimiter(";");

        // when
        boolean result = delimiters.isHaveCustomerDelimiter();

        // then
        assertThat(result).isTrue();
    }
}
