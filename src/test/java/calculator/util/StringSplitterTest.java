package calculator.util;

import calculator.domain.vo.Delimiter;
import calculator.domain.vo.Expression;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringSplitterTest {

    @Test
    @DisplayName("쉼표 구분자로 분리")
    void 쉼표로_분리() {
        Expression expression = new Expression("1,2,3");
        Delimiter delimiter = Delimiter.of(expression);

        String[] tokens = StringSplitter.split(expression, delimiter);

        assertThat(tokens).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("콜론 구분자로 분리")
    void 콜론으로_분리() {
        Expression expression = new Expression("1:2:3");
        Delimiter delimiter = Delimiter.of(expression);

        String[] tokens = StringSplitter.split(expression, delimiter);

        assertThat(tokens).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("혼합 구분자로 분리")
    void 혼합_구분자로_분리() {
        Expression expression = new Expression("1,2:3");
        Delimiter delimiter = Delimiter.of(expression);

        String[] tokens = StringSplitter.split(expression, delimiter);

        assertThat(tokens).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("커스텀 구분자로 분리")
    void 커스텀_구분자로_분리() {
        Expression expression = new Expression("//;\n1;2;3");
        Delimiter delimiter = Delimiter.of(expression);

        String[] tokens = StringSplitter.split(expression, delimiter);

        assertThat(tokens).containsExactly("1", "2", "3");
    }

    @Test
    @DisplayName("빈 토큰 발생 시 예외")
    void 빈_토큰_예외() {
        Expression expression1 = new Expression("1,,2");
        Delimiter delimiter1 = Delimiter.of(expression1);

        Expression expression2 = new Expression("1,2,");
        Delimiter delimiter2 = Delimiter.of(expression2);

        assertThatThrownBy(() -> StringSplitter.split(expression1, delimiter1))
                .isInstanceOf(IllegalArgumentException.class);
        assertThatThrownBy(() -> StringSplitter.split(expression2, delimiter2))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("빈 문자열 처리")
    void 빈_문자열_처리() {
        Expression expression = new Expression("");
        Delimiter delimiter = Delimiter.of(expression);

        String[] tokens = StringSplitter.split(expression, delimiter);

        assertThat(tokens).isEmpty();
    }
}
