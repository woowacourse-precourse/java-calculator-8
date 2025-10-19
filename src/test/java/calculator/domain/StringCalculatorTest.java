package calculator.domain;

import calculator.domain.Delimiter;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class StringCalculatorTest {

    @Test
    public void 문자열_덧셈_계산기() {
        StringCalculator calculator = new StringCalculator();

        assertEquals(6, calculator.add("1,2:3"));
        assertEquals(0, calculator.add(""));
        assertEquals(15, calculator.add("//;\n1;2;3;4;5"));
    }
}
