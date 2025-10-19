package calculator;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import org.junit.jupiter.api.Test;

class StringCalculatorTest {
    
    private final StringCalculator calculator = new StringCalculator();
    
    @Test
    void 빈_문자열_입력() {
        int result = calculator.calculate("");
        assertThat(result).isEqualTo(0);
    }
    
    @Test
    void null_입력() {
        int result = calculator.calculate(null);
        assertThat(result).isEqualTo(0);
    }
    
    @Test
    void 기본_구분자_쉼표() {
        int result = calculator.calculate("1,2,3");
        assertThat(result).isEqualTo(6);
    }
    
    @Test
    void 기본_구분자_콜론() {
        int result = calculator.calculate("1:2:3");
        assertThat(result).isEqualTo(6);
    }
    
    @Test
    void 기본_구분자_혼용() {
        int result = calculator.calculate("1,2:3");
        assertThat(result).isEqualTo(6);
    }
    
    @Test
    void 커스텀_구분자() {
        int result = calculator.calculate("//;\n1;2;3");
        assertThat(result).isEqualTo(6);
    }
    
    @Test
    void 커스텀_구분자와_기본_구분자_혼용() {
        int result = calculator.calculate("//;\n1;2:3");
        assertThat(result).isEqualTo(6);
    }
    
    @Test
    void 음수_입력_예외() {
        assertThatThrownBy(() -> calculator.calculate("1,-2,3"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("음수는 허용되지 않습니다: -2");
    }
    
    @Test
    void 숫자가_아닌_값_예외() {
        assertThatThrownBy(() -> calculator.calculate("1,a,3"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("숫자가 아닌 값입니다: a");
    }
    
    @Test
    void 잘못된_커스텀_구분자_형식_예외() {
        assertThatThrownBy(() -> calculator.calculate("//ab\n1,2,3"))
            .isInstanceOf(IllegalArgumentException.class)
            .hasMessage("커스텀 구분자는 한 글자만 허용됩니다: ab");
    }
}