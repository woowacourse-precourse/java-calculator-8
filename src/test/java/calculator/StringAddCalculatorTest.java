package calculator;

import calculator.domain.StringAddCalculator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.*;


public class StringAddCalculatorTest {

    final StringAddCalculator calc = new StringAddCalculator();

    @Test void F01_빈입력은0() {
        assertThat(calc.add("")).isEqualTo(0);
        assertThat(calc.add(null)).isEqualTo(0);
    }

    @Test void F02F03_기본구분자() {
        assertThat(calc.add("1,2:3")).isEqualTo(6);
        assertThat(calc.add("3:2,1")).isEqualTo(6);
        assertThat(calc.add("0,0:0")).isEqualTo(0);
    }

    @Test void F02F03_커스텀구분자_단일문자() {
        assertThat(calc.add("//;\n1;2;3")).isEqualTo(6);
        assertThat(calc.add("//-\n1-2-3")).isEqualTo(6);

    }
    @Test void F02F03_커스텀구분자_특수문자(){
        assertThat(calc.add("//.\n1.2.3")).isEqualTo(6);
        assertThat(calc.add("//|\n1|2|3")).isEqualTo(6);
    }
    @Test
    @DisplayName("F04: 기본 구분자에서 빈 토큰이면 예외 (예: 1,,2)")
    void 기본구분자_빈토큰_예외() {
        assertThatThrownBy(() -> calc.add("1,,2"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("F04: 기본 구분자에서 숫자 아님이면 예외 (예: 1,a,3)")
    void 기본구분자_숫자아님_예외() {
        assertThatThrownBy(() -> calc.add("1,a,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("F04: 커스텀 구분자에서 빈 토큰이면 예외 (예: //;\\n1;;2)")
    void 커스텀구분자_빈토큰_예외() {
        assertThatThrownBy(() -> calc.add("//;\n1;;2"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("F04: 커스텀 구분자에서 숫자 아님이면 예외 (예: //|\\n1|x|3)")
    void 커스텀구분자_숫자아님_예외() {
        assertThatThrownBy(() -> calc.add("//|\n1|x|3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    @DisplayName("F05: 기본 구문자에서 음수면 예외")
    void 기본구문자_음수_예외(){
        assertThatThrownBy(() -> calc.add("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    @DisplayName("F05:커스텀 구분자에서 음수면 예외")
    void 커스텀구분자_음수_예외(){
        assertThatThrownBy(() -> calc.add("\\;\n1;-2;3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
    @Test
    @DisplayName("F05:공백 포함 음수도 예외")
    void 공백포함_음수_예외() {
        assertThatThrownBy(()->calc.add("1,-2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }





}
