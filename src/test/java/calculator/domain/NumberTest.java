package calculator.domain;

import static org.junit.jupiter.api.Assertions.assertDoesNotThrow;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.math.BigDecimal;
import model.domain.Number;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.DisplayNameGeneration;
import org.junit.jupiter.api.DisplayNameGenerator;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayNameGeneration(DisplayNameGenerator.ReplaceUnderscores.class)
class NumberTest {

    @Nested
    @DisplayName("생성/검증")
    class Creation {

        @Test
        void null값을_던지면_예외발생() {
            IllegalArgumentException ex =
                    assertThrows(IllegalArgumentException.class, () -> new Number((BigDecimal) null));
            assertEquals("값을 넣어 주세요", ex.getMessage());
        }

        @Test
        void 숫자0을_던지면_예외발생() {
            IllegalArgumentException ex =
                    assertThrows(IllegalArgumentException.class, () -> new Number(BigDecimal.ZERO));
            assertEquals("0 이하의 숫자는 허용되지 않습니다.", ex.getMessage());
        }

        @Test
        void 음수의_숫자를_던지면_예외발생() {
            IllegalArgumentException ex =
                    assertThrows(IllegalArgumentException.class, () -> new Number(new BigDecimal("-0.01")));
            assertEquals("0 이하의 숫자는 허용되지 않습니다.", ex.getMessage());
        }

        @Test
        void 올바른_소수_입력은_정상적으로_생성된다() {
            assertDoesNotThrow(() -> new Number("0.0001"));
        }

        @Test
        void 올바른_정수_입력은_정상적으로_생성된다() {
            assertDoesNotThrow(() -> new Number("1234"));
        }
    }
}

