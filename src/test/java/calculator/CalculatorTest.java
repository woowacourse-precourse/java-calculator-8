package calculator;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;

import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class CalculatorTest {

    @ParameterizedTest
    @MethodSource("provideNums")
    void 주어진_숫자를_더한다(Integer answer, List<Integer> nums) throws Exception {
        //given
        Calculator calculator = new Calculator();

        //when
        int sum = calculator.addAll(nums);

        //then
        assertEquals(answer, sum);
    }

    @Test
    void 덧셈_결과가_최댓값을_넘기면_예외를_던진다() throws Exception {
        Calculator calculator = new Calculator();
        List<Integer> bigNums = List.of(1_000_000_000, 1_000_000_000, 1_000_000_000);

        assertThrows(IllegalArgumentException.class, () -> calculator.addAll(bigNums));
    }

    // return 총합, 숫자 리스트
    private static Stream<Arguments> provideNums() {
        return Stream.of(
                Arguments.of(6, List.of(1, 2, 3)),
                Arguments.of(305, List.of(271, 28, 6)),
                Arguments.of(0, List.of(Integer.MIN_VALUE, 1, Integer.MAX_VALUE))
        );
    }

}