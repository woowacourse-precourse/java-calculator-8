package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class NumbersTest {

    @ParameterizedTest
    @CsvSource(value = {
            "1,2,3|6",
            "3,5,7,8|23"
    }, delimiter = '|')
    void sumTest(String input, int expected) {
        // given
        Set<Integer> numberSet = Arrays.stream(input.split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toSet());
        Numbers numbers = new Numbers(numberSet);

        // when

        // then
        assertThat(numbers.sum()).isEqualTo(expected);
    }
}