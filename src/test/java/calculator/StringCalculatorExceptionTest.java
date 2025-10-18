package calculator;

import calculator.domain.StringCalculator;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertThrows;

public class StringCalculatorExceptionTest {
    StringCalculator calc = new StringCalculator();

    // 음수, 0 입력
    @Test
    void nonPositive_shouldThrow(){
        assertThrows(IllegalArgumentException.class, () -> calc.add("o"));
        assertThrows(IllegalArgumentException.class, () -> calc.add("-1"));
        assertThrows(IllegalArgumentException.class, () -> calc.add("1,-2"));
        assertThrows(IllegalArgumentException.class, () -> calc.add("//;\n1;0;2"));
    }

    // 숫자 X, 빈 토큰 입력
    @Test
    void nonNumericOrEmptyToken_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("1,a:2"));
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("1,,2"));
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("//;\n1;2;;3"));
    }

    // 미선언 구분자 사용
    @Test
    void undeclaredDelimiter_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("1;2"));
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("4^5"));
    }

    //커스텀 구분자 오류
    @Test
    void customHeaderSyntaxError_shouldThrow() {
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("//;1;2"));     // \n 누락
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("//\n1,2"));     // 비어있는 커스텀
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("//ab\n1ab2"));  // 단일문자 아님
        assertThrows(IllegalArgumentException.class, () -> new StringCalculator().add("//1\n1 2 3"));  // 숫자 구분자
    }
}
