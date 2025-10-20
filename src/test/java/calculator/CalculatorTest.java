package calculator;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class CalculatorTest {

    Calculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new Calculator();
    }

    @Test
    @DisplayName("null 입력 시 0 반환")
    void calculate_null_input() {
        assertEquals(0, calculator.calculate(null));
    }

    @Test
    @DisplayName("빈 문자열 입력 시 0 반환")
    void calculate_empty_input() {
        assertEquals(0, calculator.calculate(""));
    }

    @Test
    @DisplayName("숫자 하나만 입력 시 해당 숫자 반환")
    void calculate_single_number() {
        assertEquals(5, calculator.calculate("5"));
    }

    @Test
    @DisplayName("쉼표(,) 구분자로 분리 후 합계 반환")
    void calculate_comma_delimiter() {
        assertEquals(6, calculator.calculate("1,2,3"));
    }

    @Test
    @DisplayName("쉼표(,)와 콜론(:) 구분자 혼용")
    void calculate_comma_or_colon_delimiter() {
        assertEquals(6, calculator.calculate("1,2:3"));
    }

    @Test
    @DisplayName("커스텀 구분자(//;\\n) 지원")
    void calculate_custom_delimiter() {
        assertEquals(6, calculator.calculate("//;\\n1;2;3"));
    }

    @Test
    @DisplayName("커스텀 구분자(//A\\n) 지원")
    void calculate_custom_delimiter_another() {
        assertEquals(15, calculator.calculate("//@\\n5@10"));
    }

    @Test
    @DisplayName("숫자 이외의 값 입력 시 예외 발생")
    void calculate_invalid_char_input() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate("1,a,2");
        });
    }

    @Test
    @DisplayName("음수 입력 시 예외 발생")
    void calculate_negative_number_input() {
        assertThrows(IllegalArgumentException.class, () -> {
            calculator.calculate("1,-2,3");
        });
    }
}