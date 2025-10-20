package calculator.model;

import static org.assertj.core.api.Assertions.assertThatThrownBy;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimitersTest {
    @Test
    @DisplayName("커스텀 구분자 문자중에 (,|:)문자가 포함되어있다면 IllegalArgumentException을 던진다")
    void customDelimiterContainsDefaultDelimiterThrowExceptionTest() {
        // given
        String customizeDelimiters = ",):";
        // when
        // then
        assertThatThrownBy(() -> Delimiters.from(customizeDelimiters))
                .isInstanceOf(IllegalArgumentException.class);
    }
}