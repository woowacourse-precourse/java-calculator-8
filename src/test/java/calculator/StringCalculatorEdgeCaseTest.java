package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorEdgeCaseTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StringCalculator();
    }

    @Test
    void 공백만_입력() {
        assertThatThrownBy(() -> calculator.add("   "))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void Integer_오버플로우_합계() {
        String input = "2147483647,1";

        int result = calculator.add(input);
        System.out.println("Overflow result: " + result);
    }

    @Test
    void 커스텀_구분자가_숫자() {
        assertThatThrownBy(() -> calculator.add("//1\n212131"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자가_공백() {
        assertThat(calculator.add("// \n1 2 3")).isEqualTo(6);
    }

    @Test
    void leading_zeros가_있는_숫자() {
        assertThat(calculator.add("01,02,03")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_형식이지만_구분자_없음() {
        assertThatThrownBy(() -> calculator.add("//\n1,2,3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 매우_많은_숫자() {
        StringBuilder sb = new StringBuilder();
        for (int i = 1; i <= 1000; i++) {
            sb.append(i);
            if (i < 1000) sb.append(",");
        }
        int expected = 1000 * 1001 / 2; // 1부터 1000까지의 합
        assertThat(calculator.add(sb.toString())).isEqualTo(expected);
    }

    @Test
    void 탭_문자_포함() {
        assertThat(calculator.add("1\t,\t2\t,\t3")).isEqualTo(6);
    }

    @Test
    void 일반_개행_문자_포함() {
        assertThatThrownBy(() -> calculator.add("1\n2\n3"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 커스텀_구분자_후_빈_문자열() {
        assertThatThrownBy(() -> calculator.add("//;\n"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
