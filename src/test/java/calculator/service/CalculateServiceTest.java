package calculator.service;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculateServiceTest {

    private final CalculateService service = new CalculateService();

    @Test
    @DisplayName("기본 구분자(, :)로 합계를 계산한다 - 1,2:3 = 6")
    void calculate_defaultDelimiters() {
        BigDecimal result = service.calculate("1,2:3");
        assertEquals(new BigDecimal("6"), result);
    }

    @Test
    @DisplayName("'.'가 구분자면 소수는 금지되고 점 기준으로 분리한다 - //.\n1.2.3 = 6")
    void calculate_dotIsDelimiter() {
        BigDecimal result = service.calculate("//.\n1.2.3");
        assertEquals(new BigDecimal("6"), result);
    }

    @Test
    @DisplayName("'.'가 구분자가 아니면 소수 허용 - 1,2.5:3 = 6.5")
    void calculate_dotAsDecimal() {
        BigDecimal result = service.calculate("1,2.5:3");
        assertEquals(new BigDecimal("6.5"), result);
    }

    @Test
    @DisplayName("본문이 공백만이면 0 반환")
    void calculate_blankBody_returnsZero() {
        assertEquals(new BigDecimal("0"), service.calculate("   "));
        assertEquals(new BigDecimal("0"), service.calculate("//;\n   "));
    }

    @Test
    @DisplayName("공백이 구분자로 등록되지 않았는데 본문에 공백이 있으면 예외")
    void calculate_spaceNotRegistered_throws() {
        assertThrows(IllegalArgumentException.class, () -> service.calculate("1 2"));
    }

    @Test
    @DisplayName("헤더에 공백 등록 시 공백으로 분리 가능 - // ⏎ 1 2  3 = 6")
    void calculate_spaceRegistered_ok() {
        BigDecimal result = service.calculate("// \n1 2  3");
        assertEquals(new BigDecimal("6"), result);
    }

    @Test
    @DisplayName("빈 문자열이면 0 반환")
    void calculate_emptyString_returnsZero() {
        assertEquals(new BigDecimal("0"), service.calculate(""));
    }
}
