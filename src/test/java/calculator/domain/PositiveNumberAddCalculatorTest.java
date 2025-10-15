package calculator.domain;

import java.util.Arrays;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class PositiveNumberAddCalculatorTest {
    @ParameterizedTest
    @CsvSource({
            "-1 0",
            "0 1"
    })
    @DisplayName("음수나 0이 있으면, 예외를 반환한다.")
    void test(String arrays) {
        List<Long> parameters = Arrays.stream(arrays.split(" "))
                .map(Long::parseLong)
                .toList();
        Assertions.assertThatThrownBy(()->new PositiveNumberAddCalculator().sum(parameters)).isInstanceOf(IllegalArgumentException.class);
    }
}