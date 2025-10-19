package test.java.calculator;

import main.java.calculator.StringCalculator;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

class StringCalculatorTest {

    private StringCalculator calculator;

    @BeforeEach
    void setUp() {
        calculator = new StringCalculator();
    }

    @Test
    @DisplayName("빈 문자열 또는 null 입력 시 0을 반환한다")
    void emptyOrNullString() {
        assertEquals(0, calculator.add(""));
        assertEquals(0, calculator.add(null));
    }

    @Test
    @DisplayName("숫자 하나를 입력하면 해당 숫자를 반환한다")
    void singleNumber() {
        assertEquals(1, calculator.add("1"));
    }

    @Test
    @DisplayName("쉼표 구분자로 두 숫자를 입력하면 합을 반환한다")
    void twoNumbersWithComma() {
        assertEquals(3, calculator.add("1,2"));
    }

    @Test
    @DisplayName("쉼표 구분자로 여러 숫자를 입력하면 합을 반환한다")
    void multipleNumbersWithComma() {
        assertEquals(6, calculator.add("1,2,3"));
    }

    @Test
    @DisplayName("콜론 구분자로 숫자를 입력하면 합을 반환한다")
    void numbersWithColon() {
        assertEquals(6, calculator.add("1:2:3"));
    }

    @Test
    @DisplayName("쉼표와 콜론을 혼합하여 사용할 수 있다")
    void mixedDelimiters() {
        assertEquals(6, calculator.add("1,2:3"));
    }

    @Test
    @DisplayName("커스텀 구분자를 사용할 수 있다")
    void customDelimiter() {
        assertEquals(6, calculator.add("//;\n1;2;3"));
    }

    @Test
    @DisplayName("커스텀 구분자로 다른 문자를 사용할 수 있다")
    void customDelimiterWithDifferentChar() {
        assertEquals(10, calculator.add("//|\n1|2|3|4"));
    }

    @Test
    @DisplayName("음수를 입력하면 예외가 발생한다")
    void negativeNumber() {
        IllegalArgumentException exception = assertThrows(
                IllegalArgumentException.class,
                () -> calculator.add("-1,2,3")
        );
        assertTrue(exception.getMessage().contains("음수는 입력할 수 없습니다"));
    }

    @Test
    @DisplayName("유효하지 않은 문자를 입력하면 예외가 발생한다")
    void invalidCharacter() {
        assertThrows(IllegalArgumentException.class, () -> calculator.add("1,a,3"));
    }
}