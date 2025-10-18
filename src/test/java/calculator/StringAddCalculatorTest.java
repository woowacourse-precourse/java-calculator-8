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





}
