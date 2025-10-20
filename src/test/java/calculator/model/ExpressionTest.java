package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.junit.jupiter.api.Assertions.assertNotNull;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class ExpressionTest {
    @Test
    @DisplayName("입력값의 //와 \\n사이에 문자는 커스텀 구분자로 구분된다.")
    void customDelimiterParsedTest() {
        // given
        String inputValue = "//;\\n1;2;3";
        String expectedValue = ";";
        // when
        // then
        assertValue(inputValue, expectedValue);
    }

    @Test
    @DisplayName("입력값의 //와 \\n사이에 문자의 길이가 2이상일때 커스텀 구분자로 구분된다")
    void multiCharDelimiterParsedTest() {
        // given
        String inputValue = "//;)\\n1;)2;)3";
        String expectedValue = ";)";
        // when
        // then
        assertValue(inputValue, expectedValue);
    }

    @Test
    @DisplayName("입력값이 //는 있고 \\n은 없는 경우 IllegalArgumentException을 던진다")
    void missingLastDelimiterTest() {
        // given
        String inputValue = "//;1;2;3";
        //when
        //then
        assertThrownException(inputValue);
    }

    @Test
    @DisplayName("입력값이 빈 문자열인 경우 IllegalArgumentException을 던진다")
    void emptyInputThrowsExceptionTest() {
        // given
        String inputValue = "";
        // when
        // then
        assertThrownException(inputValue);
    }

    @Test
    @DisplayName("커스텀 구분자가 없을 경우 빈 커스텀 구분자를 반환한다.")
    void noCustomDelimiterReturnEmptyHeaderTest() {
        // given
        String inputValue = "1;2;3";
        // when
        Expression expression = Expression.parse(inputValue);

        // then
        assertNotNull(expression);
        assertThat(expression.getCustomDelimiter()).isEmpty();
    }

    private void assertValue(String inputValue, String expectedValue) {
        // when
        Expression expression = Expression.parse(inputValue);
        // then
        assertNotNull(expression);
        assertThat(expression.getCustomDelimiter()).isEqualTo(expectedValue);
    }

    private void assertThrownException(String inputValue) {
        assertThatThrownBy(() -> Expression.parse(inputValue))
                .isInstanceOf(IllegalArgumentException.class);
    }
}