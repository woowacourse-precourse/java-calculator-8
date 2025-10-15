package calculator.domain;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class StringCalculatorTest {

    private final StringCalculator calculator = new StringCalculator();

    @ParameterizedTest
    @ValueSource(strings = {"", " ", "   "})
    void calculateSum_nullOrEmptyInput_returnsZero(String input) {
        assertThat(calculator.calculateSum(input)).isZero();
    }

    @ParameterizedTest
    @CsvSource({
            "'1,2,3', 6",
            "'1,2:3', 6",
            "'1,2:3,4', 10"
    })
    void calculateSum_defaultSeparators(String input, long expected) {
        assertThat(calculator.calculateSum(input)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "'//;\\n1;2;3', 6",
            "'//,\\n1,2,3', 6",
            "'//|\\n1|2|3', 6",
            "'//.\\n1.2.3', 6",
            "'//*\\n1*2*3', 6",
            "'////\\n1//2//3', 6",
            "'//and\\n1and2and3', 6"
    })
    void calculateSum_customSeparator(String input, long expected) {
        assertThat(calculator.calculateSum(input)).isEqualTo(expected);
    }

    @ParameterizedTest
    @ValueSource(strings = {"1,-2,3", "-1,2,3"})
    void calculateSum_negativeNumber_throwsException(String input) {
        assertThatThrownBy(() -> calculator.calculateSum(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수");
    }

    @ParameterizedTest
    @ValueSource(strings = {"1,2a,3", "1,abc,3"})
    void calculateSum_invalidNumberFormat_throwsException(String input) {
        assertThatThrownBy(() -> calculator.calculateSum(input))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자 형식");
    }

    @ParameterizedTest
    @CsvSource({
            "',1,2,3', 6",
            "'1,2,3,,', 6",
            "'1,,2,3', 6",
            "'//;\\n1;;2;3', 6",
            "'////\\n1//2//3', 6"
    })
    void calculateSum_emptyTokensIgnored(String input, long expected) {
        assertThat(calculator.calculateSum(input)).isEqualTo(expected);
    }

    @ParameterizedTest
    @CsvSource({
            "'//|\\n1,2|3', 6",
            "'//and\\n1,2and3', 6"
    })
    void calculateSum_multipleSeparators(String input, long expected) {
        assertThat(calculator.calculateSum(input)).isEqualTo(expected);
    }
}