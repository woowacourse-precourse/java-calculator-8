package calculator.util;

import static org.assertj.core.api.Assertions.assertThat;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorUtilTest {
    @Test
    void splitStringNum() {
        assertThat(CalculatorUtil.splitStringNum("1,2:3", ",:")).containsExactly("1", "2", "3");
        assertThat(CalculatorUtil.splitStringNum("1  2 3", " ")).containsExactly("1", "", "2", "3");
    }


    @Test
    @DisplayName("문자열 배열을 BigDecimal 리스트로 변환한다")
    void convertStringArrayToBigDecimalList() {
        String[] input = {"1", "2.5", "3.00"};

        List<BigDecimal> result = CalculatorUtil.toBigDecimal(input);

        assertThat(result).hasSize(3).containsExactly(
                new BigDecimal("1"), new BigDecimal("2.5"), new BigDecimal("3.00"));
    }


    @Test
    @DisplayName("배열이 비어 있으면 빈 리스트 반환")
    void emptyArrayReturnsEmptyList() {
        String[] input = {};

        List<BigDecimal> result = CalculatorUtil.toBigDecimal(input);
        assertThat(result).isEmpty();
    }
}