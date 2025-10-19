package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.exception.ExceptionMessage;
import calculator.exception.IllegalDelimiterException;
import java.util.List;
import org.junit.jupiter.api.Test;

class DelimitersTest {

    @Test
    void 커스텀_구분자가_있을_시_true를_반환한다() {
        // given
        String input = "//;\\n1" ;
        Delimiters delimiters = new Delimiters();

        // when
        boolean result = delimiters.isValidCustomDelimiter(input);

        // then
        assertThat(result).isTrue();
    }

    @Test
    void 커스텀_구분자가_올바르게_닫히지_않으면_예외가_발생한다() {
        // given
        String input = "//:1:2;3" ;
        Delimiters delimiters = new Delimiters();

        // when, then
        assertThatThrownBy(() -> delimiters.isValidCustomDelimiter(input))
                .isInstanceOf(IllegalDelimiterException.class)
                .hasMessage(ExceptionMessage.WRONG_CUSTOM_DELIMITER_FORMAT.getMessage());
    }

    @Test
    void 커스텀_구분자가_공백일_시_예외가_발생한다() {
        // given
        String input = "//\n1" ;
        Delimiters delimiters = new Delimiters();

        // when, then
        assertThatThrownBy(() -> delimiters.isValidCustomDelimiter(input))
                .isInstanceOf(IllegalDelimiterException.class)
                .hasMessage(ExceptionMessage.WRONG_CUSTOM_DELIMITER_FORMAT.getMessage());
    }

    @Test
    void 커스텀_구분자가_없을_경우_false를_반환한다() {
        // given
        String input = "1:2,3" ;
        Delimiters delimiters = new Delimiters();

        // when
        boolean result = delimiters.isValidCustomDelimiter(input);

        // then
        assertThat(result).isFalse();
    }

    @Test
    void 커스텀_문자가_한글자일_경우_정상동작을_검증한다() {
        // given
        String input = "//!\\n1:2!3" ;
        Delimiters delimiters = new Delimiters();

        // when
        delimiters.parseCustomDelimiterAndSave(input);

        // then
        boolean result = delimiters.isHaveCustomerDelimiter();
        assertThat(result).isTrue();
    }

    @Test
    void 커스텀_문자가_한_글자_초과일_경우_정상동작을_검증한다() {
        // given
        String input = "//!;\\n1:2!3" ;
        Delimiters delimiters = new Delimiters();

        // when
        delimiters.parseCustomDelimiterAndSave(input);

        // then
        List<Character> customDelimiters = delimiters.getCustomDelimiters();
        assertThat(customDelimiters)
                .hasSize(2)
                .containsExactly('!', ';');
    }

    @Test
    void 커스텀_문자가_숫자일_시_예외가_발생한다() {
        // given
        String input = "//2\\n1:22" ;
        Delimiters delimiters = new Delimiters();

        // when, then
        assertThatThrownBy(() -> delimiters.parseCustomDelimiterAndSave(input))
                .isInstanceOf(IllegalDelimiterException.class)
                .hasMessage(ExceptionMessage.DELIMITER_CONTAINS_NUMBER.getMessage());
    }

    @Test
    void 중복된_커스텀_문자_입력_시_예외가_발생한다() {
        // given
        String input = "//;;\\n1" ;
        Delimiters delimiters = new Delimiters();

        // when, then
        assertThatThrownBy(() -> delimiters.parseCustomDelimiterAndSave(input))
                .isInstanceOf(IllegalDelimiterException.class)
                .hasMessage(ExceptionMessage.DUPLICATED_CUSTOM_DELIMITER.getMessage());
    }

    @Test
    void 커스텀_구분자가_기본_구분자와_중복될_경우_예외가_발생한다() {
        // given
        String input = "//:\\n1:2,3" ;
        Delimiters delimiters = new Delimiters();

        // when, then
        assertThatThrownBy(() -> delimiters.parseCustomDelimiterAndSave(input))
                .isInstanceOf(IllegalDelimiterException.class)
                .hasMessage(ExceptionMessage.DEFAULT_DELIMITER_NOT_ALLOWED.getMessage());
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
        delimiters.parseCustomDelimiterAndSave("//;\\n1,2;3");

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
        delimiters.parseCustomDelimiterAndSave("//;\\n1,2;3");

        // when
        boolean result = delimiters.isHaveCustomerDelimiter();

        // then
        assertThat(result).isTrue();
    }
}
