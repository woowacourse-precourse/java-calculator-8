package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.Set;
import java.util.stream.Collectors;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.EmptySource;
import org.junit.jupiter.params.provider.NullAndEmptySource;
import org.junit.jupiter.params.provider.NullSource;
import org.junit.jupiter.params.provider.ValueSource;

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

    @ParameterizedTest
    @NullSource
    @EmptySource
    @NullAndEmptySource
    void nullEmptyNumbersTest(Set<Integer> set) {
        // given
        // when
        // then
        assertThatThrownBy(() -> new Numbers(set)).isExactlyInstanceOf(IllegalArgumentException.class);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "-1",
            "0,1"
    })
    void invalidNumbersTest(String input) {
        // given
        Set<Integer> numberSet = Arrays.stream(input.split(","))
                .map(Integer::parseInt)
                .collect(Collectors.toSet());

        // when
        // then
        assertThatThrownBy(() -> new Numbers(numberSet)).isExactlyInstanceOf(IllegalArgumentException.class);
    }
}