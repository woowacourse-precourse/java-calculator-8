package calculator.domain;


import java.util.Arrays;
import java.util.List;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;

class AddCalculatorTest {
    @ParameterizedTest
    @DisplayName("롱 범위까지 덧샘이 된다")
    @CsvSource({
            "1 2 3 4,10",
            "10 2,12",
            "2147483647 1 , 2147483648"
    })
    void add(String arrays, Long expect) {
        List<Long> parameters = Arrays.stream(arrays.split(" "))
                .map(Long::parseLong)
                .toList();

        long result = new AddCalculator(parameters).sum();
        Assertions.assertThat(result).isEqualTo(expect);
    }
}