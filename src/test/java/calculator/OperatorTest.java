package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

import java.util.ArrayList;
import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OperatorTest {

    private final Operator operator = new Operator();

    @Nested
    class Addition {

        @Test
        @DisplayName("[정상] 덧셈 결과가 long 타입을 초과하지 않으면 덧셈 결과를 반환한다.")
        void testAddition() {
            // given
            ArrayList<Long> digits = new ArrayList<>(List.of(1L, 2L, 3L, 4L, 5L, 6L, 7L, 8L, 9L));
            long expectedSum = 45L;

            // when
            long result = operator.execute(digits);

            // then
            assertEquals(expectedSum, result);
        }

        @Test
        @DisplayName("[예외] 덧셈 결과가 long 타입의 범위를 초과하면 예외를 발생시킨다.")
        void testAdditionWhenOverflow() {
            // given
            ArrayList<Long> digits = new ArrayList<>(List.of(9223372036854775807L, 2L));

            // when, then
            assertThrows(ArithmeticException.class, () -> operator.execute(digits));
        }
    }
}
