package calculator;

// 테스트 어노테이션
import org.junit.jupiter.api.Test;
// 검증(assertThat)
import static org.assertj.core.api.Assertions.assertThat;

class StringCalculatorTest {

    // "" (빈 문자열)이면 0을 돌려야 한다
    @Test
    void emptyString_returns0() {
        assertThat(StringCalculator.add("")).isEqualTo(0);
    }

    // "1,2:3" 같이 쉼표/콜론을 구분자로 합산해야 한다
    @Test
    void sum_with_comma_and_colon() {
        assertThat(StringCalculator.add("1,2:3")).isEqualTo(6);
    }

    // 커스텀 구분자: "//;\n1;2;3" -> 6
    @Test
    void custom_delimiter_semicolon() {
        assertThat(StringCalculator.add("//;\n1;2;3")).isEqualTo(6);
    }
}
