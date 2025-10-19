package calculator.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import calculator.common.Body;
import calculator.model.Delimiters;
import calculator.utils.NumbersParser;
import java.math.BigDecimal;
import java.util.List;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumbersParserTest {

    @Test
    void parse_nullOrBlankBody_returnsZero() {
        Delimiters d = new Delimiters(Set.of(",", ":"), "\\Q,\\E|\\Q:\\E");
        assertEquals(List.of(BigDecimal.ZERO), NumbersParser.parse(new Body("   "), d));
        assertEquals(List.of(BigDecimal.ZERO), NumbersParser.parse(new Body(null), d));
    }

    @Test
    void parse_defaultDelims_ok() {
        Delimiters d = new Delimiters(Set.of(",", ":"), "\\Q,\\E|\\Q:\\E");
        List<BigDecimal> out = NumbersParser.parse(new Body("1,2:3"), d);
        assertEquals(List.of(new BigDecimal("1"), new BigDecimal("2"), new BigDecimal("3")), out);
    }

    @Test
    @DisplayName("'.'가 구분자면 '1.2.3'은 1,2,3으로 분리되어 예외 없음")
    void dotDelimiter_splitsOnDot_noException() {
        Delimiters d = new Delimiters(Set.of(",", ":", "."), "\\Q,\\E|\\Q:\\E|\\Q.\\E");
        List<BigDecimal> out = NumbersParser.parse(new Body("1.2.3"), d);
        assertEquals(List.of(new BigDecimal("1"), new BigDecimal("2"), new BigDecimal("3")), out);
    }

    @Test
    @DisplayName("'.'가 구분자가 아니면 소수는 허용된다")
    void dotNotDelimiter_decimalsAllowed() {
        Delimiters d = new Delimiters(Set.of(",", ":"), "\\Q,\\E|\\Q:\\E");

        List<BigDecimal> out = NumbersParser.parse(new Body("1,2.5:3"), d);
        assertEquals(
                List.of(new BigDecimal("1"), new BigDecimal("2.5"), new BigDecimal("3")),
                out
        );
    }

    @Test
    void parse_dotAsDecimal_thenDecimalsAllowed() {
        Delimiters d = new Delimiters(Set.of(",", ":"), "\\Q,\\E|\\Q:\\E");
        List<BigDecimal> out = NumbersParser.parse(new Body("1,2.5:3"), d);
        assertEquals(List.of(new BigDecimal("1"), new BigDecimal("2.5"), new BigDecimal("3")), out);
    }

    @Test
    void parse_spaceNotRegistered_thenThrows() {
        Delimiters d = new Delimiters(Set.of(",", ":"), "\\Q,\\E|\\Q:\\E");
        assertThrows(IllegalArgumentException.class,
                () -> NumbersParser.parse(new Body("1 2"), d));
    }

    @Test
    void parse_spaceRegistered_thenOk() {
        Delimiters d = new Delimiters(Set.of(",", ":", " "), "\\Q,\\E|\\Q:\\E|\\Q \\E");
        List<BigDecimal> out = NumbersParser.parse(new Body("1 2  3"), d);
        assertEquals(List.of(new BigDecimal("1"), new BigDecimal("2"), new BigDecimal("3")), out);
    }
}
