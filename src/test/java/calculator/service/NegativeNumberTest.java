package calculator.service;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import org.junit.jupiter.api.Test;

public class NegativeNumberTest {
    @Test
    void 음수일_경우_예외_발생_기본구분자() {
        StringCalculator calc = new StringCalculator();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> calc.add("1,-2:3"));
        assertTrue(e.getMessage().contains("양수가 아닌 수: -2 포함되었습니다."));
    }

    @Test
    void 음수일_경우_예외_발생_커스텀구분자() {
        StringCalculator calc = new StringCalculator();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> calc.add("//^\n1^-2^3"));
        assertTrue(e.getMessage().contains("양수가 아닌 수: -2 포함되었습니다."));
    }

    @Test
    void 음수일_경우_예외_발생_기본_커스텀_구분자() {
        StringCalculator calc = new StringCalculator();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> calc.add("//|\n1,-2:3"));
        assertTrue(e.getMessage().contains("양수가 아닌 수: -2 포함되었습니다."));
    }

    @Test
    void 음수일_경우_예외_발생_기본_커스틈_공백_구분자() {
        StringCalculator calc = new StringCalculator();
        IllegalArgumentException e = assertThrows(IllegalArgumentException.class, () -> calc.add("//)\n1)-2:,  ,::3)"));
        assertTrue(e.getMessage().contains("양수가 아닌 수: -2 포함되었습니다."));
    }
}
