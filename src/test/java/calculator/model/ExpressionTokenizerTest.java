package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.stream.Stream;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

class ExpressionTokenizerTest {

    private ExpressionTokenizer tokenizer;

    static Stream<Arguments> provideBasicDelimiterTestCases() {
        return Stream.of(
                Arguments.of(",", "1,2,3", new String[]{"1", "2", "3"}),
                Arguments.of(":", "1:2:3", new String[]{"1", "2", "3"}),
                Arguments.of(",:", "1,2:3", new String[]{"1", "2", "3"})
        );
    }

    static Stream<Arguments> provideRegexDelimiterTestCases() {
        return Stream.of(
                Arguments.of(".?^$+?{}", "1.2?3^4$5+6{7}8", new String[]{"1", "2", "3", "4", "5", "6", "7", "8"}),
                Arguments.of("[]\\|()", "1[2]3\\4|5(6)7", new String[]{"1", "2", "3", "4", "5", "6", "7"})
        );
    }

    static Stream<Arguments> provideWhitespaceAndEmptyTestCases() {
        return Stream.of(
                Arguments.of(",", " 1 , 2 , 3 ", new String[]{"1", "2", "3"}),
                Arguments.of(",", "1,,2,,3", new String[]{"1", "2", "3"}),
                Arguments.of(",:", " 1 ,, 2 : : 3 ", new String[]{"1", "2", "3"})
        );
    }

    @BeforeEach
    void setUp() {
        tokenizer = new ExpressionTokenizer();
    }

    @ParameterizedTest
    @MethodSource("provideBasicDelimiterTestCases")
    @DisplayName("일반 문자로 문자열을 분리한다")
    void splitByBasicDelimiters(String operators, String expression, String[] expected) {
        String[] result = tokenizer.getOperands(expression, operators);

        assertThat(result).containsExactly(expected);
    }

    @ParameterizedTest
    @MethodSource("provideRegexDelimiterTestCases")
    @DisplayName("정규식 키워드에 포함된 문자로 문자열을 분리한다")
    void splitByRegexDelimiters(String operators, String expression, String[] expected) {
        String[] result = tokenizer.getOperands(expression, operators);

        assertThat(result).containsExactly(expected);
    }

    @ParameterizedTest
    @MethodSource("provideWhitespaceAndEmptyTestCases")
    @DisplayName("공백을 제거하고 빈 문자열을 무시하여 분리한다")
    void splitWithWhitespaceAndEmpty(String operators, String expression, String[] expected) {
        String[] result = tokenizer.getOperands(expression, operators);

        assertThat(result).containsExactly(expected);
    }
}
