package calculator;

import calculator.domain.Expression;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.DisplayName;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ExpressionTest {

    @Test
    @DisplayName("빈 문자열 입력 시 0을 반환")
    void 빈_문자열_입력_시_0_반환() {
        String input = "";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("공백만 있는 문자열 입력 시 0을 반환")
    void 공백_문자열_입력_시_0_반환() {
        String input = "   ";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(0);
    }

    @Test
    @DisplayName("쉼표로 구분된 숫자들의 합을 반환")
    void 쉼표_구분_숫자_합산() {
        String input = "1,2";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(3);
    }

    @Test
    @DisplayName("콜론(:)으로 구분된 숫자들의 합을 반환")
    void 콜론_구분_숫자_합산() {
        String input = "1:2:3";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("쉼표(,)와 콜론(:)이 혼합된 구분자로 숫자들의 합을 반환")
    void 혼합_구분자_숫자_합산() {
        String input = "1,2:3";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("단일 숫자 입력 시 해당 숫자를 반환")
    void 단일_숫자_반환() {
        String input = "7";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(7);
    }

    @Test
    @DisplayName("커스텀 구분자로 구분된 숫자들의 합을 반환")
    void 커스텀_구분자_숫자_합산() {
        String input = "//;\n1;2;3";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("다문자 커스텀 구분자로 구분된 숫자들의 합을 반환")
    void 다문자_커스텀_구분자_숫자_합산() {
        String input = "//***\n2***3***4";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(9);
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자가 혼합된 경우 커스텀 구분자만 사용")
    void 커스텀_구분자_혼합_처리() {
        String input = "//#\n1,2:3#4";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(10);
    }

    @Test
    @DisplayName("음수가 포함된 경우 IllegalArgumentException을 발생시킨다")
    void 음수_입력_시_예외_발생() {
        String input = "1,-2,3";
        
        assertThatThrownBy(() -> new Expression(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("음수는 허용되지 않습니다: -2");
    }

    @Test
    @DisplayName("숫자가 아닌 문자가 포함된 경우 IllegalArgumentException을 발생시킨다")
    void 비숫자_입력_시_예외_발생() {
        String input = "1,a:3";
        
        assertThatThrownBy(() -> new Expression(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("유효하지 않은 입력입니다.");
    }

    @Test
    @DisplayName("잘못된 커스텀 구분자 형식인 경우 IllegalArgumentException을 발생시킨다")
    void 잘못된_커스텀_구분자_형식_시_예외_발생() {
        String input = "//;\r1;2;3";
        
        assertThatThrownBy(() -> new Expression(input))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("커스텀 구분자 형식 오류");
    }

    @Test
    @DisplayName("큰 숫자들의 합을 올바르게 계산")
    void 큰_숫자_합산() {
        String input = "100,200,300";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(600);
    }

    @Test
    @DisplayName("0이 포함된 숫자들의 합을 올바르게 계산")
    void 영_포함_숫자_합산() {
        String input = "1,0,3";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(4);
    }

    @Test
    @DisplayName("구분자 사이에 공백이 있는 경우 공백을 무시하고 계산")
    void 구분자_사이_공백_처리() {
        String input = "1, 2, 3";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(6);
    }

    @Test
    @DisplayName("연속된 구분자가 있는 경우 빈 문자열을 무시하고 계산")
    void 연속_구분자_처리() {
        String input = "1,,3";
        
        Expression expression = new Expression(input);
        int result = expression.sum();
        
        assertThat(result).isEqualTo(4);
    }
}
