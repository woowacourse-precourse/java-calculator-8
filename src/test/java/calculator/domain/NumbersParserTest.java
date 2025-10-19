package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

class NumbersParserTest {

    @ParameterizedTest
    @ValueSource(strings = {
            "5",
            "1;2;3",
            "1;5;10;100"
    })
    @DisplayName("커스텀 구분자 숫자 파싱 성공")
    void parseNumbersFromCustomDelimiter(String numberString) {
        // given
        List<Integer> numList = Arrays.stream(numberString.split(";")).map(Integer::parseInt).toList();
        NumbersParser numbersParser = new CustomNumbersParser(";", numberString);

        // when
        Numbers numbers = numbersParser.parseNumbers();

        // then
        assertThat(numbers).isEqualTo(new Numbers(numList));
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "5",
            "1,2,3",
            "1,5:10,100"
    })
    @DisplayName("기본 구분자 숫자 파싱 성공")
    void parseNumbersFromDefaultDelimiter(String numberString) {
        // given
        List<Integer> numList = Arrays.stream(numberString.split("[,:]")).map(Integer::parseInt).toList();
        NumbersParser numbersParser = new DefaultNumbersParser(numberString);

        // when
        Numbers numbers = numbersParser.parseNumbers();

        // then
        assertThat(numbers).isEqualTo(new Numbers(numList));
    }
}