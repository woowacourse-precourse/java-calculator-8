package calculator;

import static org.junit.jupiter.api.Assertions.assertThrows;

import calculator.calculator.Calculator;
import calculator.calculator.StringCalculator;
import java.util.List;
import java.util.stream.Stream;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.MethodSource;

class StringCalculatorTest {

    @DisplayName("계산 시 숫자형식이 아닌 문자열이 존재하면 예외를 던진다.")
    @ParameterizedTest
    @MethodSource("provideInvalidNumbers")
    void calculateSum_if_invalid_number_format_then_throw_exception(final List<String> input) {
        // given
        final StringCalculator stringCalculator = new StringCalculator(new Calculator());

        // when & then
        assertThrows(IllegalArgumentException.class, () -> stringCalculator.calculateSum(input));
    }

    private static Stream<List<String>> provideInvalidNumbers() {
        return Stream.of(
                List.of("-1", "2", "3"),
                List.of("1", "a", "3")
        );
    }
}
