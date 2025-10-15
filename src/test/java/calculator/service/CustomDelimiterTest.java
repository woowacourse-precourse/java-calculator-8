package calculator.service;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class CustomDelimiterTest {

    @Test
    @DisplayName("헤더 없이 기본 구분자만 사용: 1,2:3 -> 6")
    void without_header_uses_default_delimiters() {
        StringCalculator calc = new StringCalculator();
        assertEquals(6, calc.add("1,2:3"));
    }

    @Test
    @DisplayName("커스텀만 사용해도 동작한다: //|\\n1|2|3 -> 6")
    void custom_only_still_works() {
        StringCalculator calc = new StringCalculator();
        assertEquals(6, calc.add("//|\n1|2|3"));
    }

    @Test
    @DisplayName("커스텀(;)과 기본(, :) 혼용을 허용한다: //;\\n1;2,3:4 -> 10")
    void allow_mixing_custom_and_default_delimiters() {
        StringCalculator calc = new StringCalculator();
        assertEquals(10, calc.add("//;\n1;2,3:4"));
    }
}
