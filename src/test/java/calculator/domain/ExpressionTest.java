package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.domain.vo.Expression;

class ExpressionTest {

    @Test
    @DisplayName("빈 문자열로 Expression 생성")
    void 빈_문자열_생성() {
        Expression expression = new Expression("");

        assertThat(expression.isEmpty()).isTrue();
    }

    @Test
    @DisplayName("일반 문자열로 Expression 생성")
    void 일반_문자열_생성() {
        Expression expression = new Expression("1,2");

        assertThat(expression.getValue()).isEqualTo("1,2");
    }

    @Test
    @DisplayName("커스텀 구분자 포함 여부 확인")
    void 커스텀_구분자_포함_여부() {
        Expression withCustom = new Expression("//;\n1;2");
        Expression withoutCustom = new Expression("1,2");

        assertThat(withCustom.hasCustomDelimiter()).isTrue();
        assertThat(withoutCustom.hasCustomDelimiter()).isFalse();
    }
}