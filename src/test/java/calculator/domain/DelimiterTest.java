package calculator.domain;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.vo.Delimiter;
import calculator.domain.vo.Expression;

class DelimiterTest {

    @Test
    @DisplayName("기본 구분자 생성")
    void 기본_구분자_생성() {
        Expression expression = new Expression("1,2:3");

        Delimiter delimiter = Delimiter.of(expression);

        assertThat(delimiter.getPattern()).contains(",", ":");
    }

    @Test
    @DisplayName("커스텀 구분자 추출")
    void 커스텀_구분자_추출() {
        Expression expression = new Expression("//;\n1;2;3");

        Delimiter delimiter = Delimiter.of(expression);

        assertThat(delimiter.getPattern()).contains(";");
    }

    @Test
    @DisplayName("잘못된 커스텀 포맷 시 예외")
    void 잘못된_커스텀_포맷_예외() {
        Expression invalidFormat1 = new Expression("//\n1,2");
        Expression invalidFormat2 = new Expression("//");

        assertThatThrownBy(() -> Delimiter.of(invalidFormat1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> Delimiter.of(invalidFormat2))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
