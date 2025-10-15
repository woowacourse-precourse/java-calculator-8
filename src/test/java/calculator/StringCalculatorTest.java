package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class StringCalculatorTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StringCalculator();
    }

    // === 빈 입력 처리 ===
    @Test
    void 빈_문자열_입력() {
        assertThat(calculator.add("")).isEqualTo(0);
    }

    @Test
    void null_입력() {
        assertThat(calculator.add(null)).isEqualTo(0);
    }

    // === 기본 구분자 통합 테스트 ===
    @Test
    void 쉼표_구분자_여러개() {
        assertThat(calculator.add("1,2,3")).isEqualTo(6);
    }

    @Test
    void 쉼표_콜론_혼합_구분자() {
        assertThat(calculator.add("1,2:3")).isEqualTo(6);
    }

    @Test
    void 단일_숫자_입력() {
        assertThat(calculator.add("5")).isEqualTo(5);
    }

    // === 커스텀 구분자 통합 테스트 ===
    @Test
    void 커스텀_구분자() {
        assertThat(calculator.add("//;\n1;2;3")).isEqualTo(6);
    }

    @Test
    void 커스텀_구분자_특수문자() {
        assertThat(calculator.add("//|\n1|2|3")).isEqualTo(6);
    }

    // === 숫자 합산 통합 테스트 ===
    @Test
    void 큰_숫자_합계() {
        assertThat(calculator.add("1000,2000,3000")).isEqualTo(6000);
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
    void Integer_오버플로우_합계() {
        assertThatThrownBy(() -> calculator.add("2147483647,1"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("Integer 범위를 초과");
    }

    // === 공백 처리 통합 테스트 ===
    @Test
    void 숫자_앞뒤_공백_처리() {
        assertThat(calculator.add(" 1 , 2 , 3 ")).isEqualTo(6);
    }

    // === 예외 처리 통합 테스트 ===
    @Test
    void 음수_입력_예외() {
        assertThatThrownBy(() -> calculator.add("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수");
    }

    @Test
    void 빈_값_포함_예외() {
        assertThatThrownBy(() -> calculator.add("1,,2"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    // === 엣지 케이스 통합 테스트 ===
    @Test
    void 커스텀_구분자가_숫자() {
        assertThatThrownBy(() -> calculator.add("//1\n212131"))
                .isInstanceOf(IllegalArgumentException.class);
    }

    @Test
    void 일반_개행_문자_포함() {
        assertThatThrownBy(() -> calculator.add("1\n2\n3"))
                .isInstanceOf(IllegalArgumentException.class);
    }
}
