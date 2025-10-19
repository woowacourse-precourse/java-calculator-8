package calculator.domain;

import calculator.domain.Delimiter;
import org.junit.jupiter.api.Test;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

public class NumbersTest {
    @Test
    void 기본_구분자_사용() {
        Delimiter d = Delimiter.of("1,2:3");
        Parser p = new Parser(d);
        Numbers numbers = p.parse();

        assertEquals(6, numbers.sum());
    }

    @Test
    void 커스텀_구분자_사용() {
        Delimiter d = Delimiter.of("//;\n1;2;3");
        Parser p = new Parser(d);
        Numbers numbers = p.parse();

        assertEquals(6, numbers.sum());
    }
}
