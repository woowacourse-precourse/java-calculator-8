package calculator.model.value;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

class OperandsExceptionTest {

    @Test
    @DisplayName("음수가 포함되면 IllegalArgumentException 발생")
    void throws_whenContainsNegative() {
        IllegalArgumentException ex = assertThrows(
                IllegalArgumentException.class,
                () -> new Operands(List.of(1, -2, 3))
        );
        assertTrue(ex.getMessage().contains("양수만 허용됩니다: "));
    }
}
