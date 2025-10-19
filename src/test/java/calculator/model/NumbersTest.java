package calculator.model;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import java.math.BigDecimal;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class NumbersTest {

    @Test
    @DisplayName("of(null)이면 NPE가 발생한다")
    void of_null_throwsNpe() {
        assertThrows(NullPointerException.class, () -> Numbers.of(null));
    }

    @Test
    @DisplayName("values()는 불변 리스트를 반환한다")
    void values_areImmutable() {
        Numbers n = Numbers.of(List.of(BigDecimal.ONE, BigDecimal.TEN));
        assertThrows(UnsupportedOperationException.class, () -> n.values().add(BigDecimal.ZERO));
    }

    @Test
    @DisplayName("sum()은 모든 값을 합산한다")
    void sum_addsAll() {
        Numbers n = Numbers.of(List.of(
                new BigDecimal("1"),
                new BigDecimal("2.5"),
                new BigDecimal("3.5")
        ));
        assertEquals(new BigDecimal("7.0"), n.sum());
    }

    @Test
    @DisplayName("toString()은 값 목록을 포함한다(디버깅 용도)")
    void toString_containsValues() {
        Numbers n = Numbers.of(List.of(new BigDecimal("3")));
        String s = n.toString();
        assertTrue(s.contains("3"));
        assertTrue(s.startsWith("Numbers"));
    }
}