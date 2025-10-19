package calculator.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.NumbersParser;
import calculator.domain.Numbers;
import calculator.util.NumbersParserGenerator;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.CsvSource;
import org.junit.jupiter.params.provider.ValueSource;

class CalculatorControllerTest {

    @ParameterizedTest
    @CsvSource(value = {
            "1=1",
            "1,2,3=6",
            "1:2:3=6",
            "1,2:3=6",
            "//;\\n1;2;3=6",
            "//가\\n1가2가3=6"
    }, delimiter = '=')
    @DisplayName("입력값 합 계산 성공")
    void addictionTest(String input, int expected) {
        // given
        NumbersParser numbersParser = NumbersParserGenerator.generate(input);
        Numbers numbers = numbersParser.parseNumbers();

        // when
        int sum = numbers.sum();

        // then
        assertThat(sum).isEqualTo(expected);
    }

    @ParameterizedTest
    @ValueSource(strings = {
            "",                 // 입력값이 공백이거나 없는 경우
            "1;2;3",            // 커스텀 구분자 지정 없이, 기본 구분자 외의 구분자를 사용한 경우
            "//;\\n1+2+3",      // 커스텀 구분자 외의 구분자를 사용한 경우
            "/;\\n1;2;3",       // 잘못된 커스텀 구분자 지정 양식을 사용한 경우
            "//;;\\n1;;2;;3",   // 커스텀 구분자의 길이가 2 이상인 경우
            "//\\n1;2;3",       // 커스텀 구분자가 없는 경우
            "!,2,3",            // 피연산자가 숫자가 아닌 문자인 경우
            "-1,2,3",           // 피연산자가 음수인 경우
            "1,0,2"             // 피연산자가 0인 경우
    })
    @DisplayName("입력값 예외 처리")
    void exceptionTest(String input) {
        assertThatThrownBy(() -> {
            NumbersParser numbersParser = NumbersParserGenerator.generate(input);
            numbersParser.parseNumbers();
        }).isExactlyInstanceOf(IllegalArgumentException.class);
    }
}