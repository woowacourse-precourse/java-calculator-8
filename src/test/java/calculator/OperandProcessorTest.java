package calculator;

import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

import static calculator.Viewer.BLANK_SPACE;
import static calculator.Viewer.EMPTY_STRING;
import static org.junit.jupiter.api.Assertions.assertThrows;

public class OperandProcessorTest {

    private final OperandProcessor operandProcessor = new OperandProcessor();

    @Nested
    class ParsingOperands {

        private static Stream<Arguments> provideStringsWithDefaultDelimiter() {
            List<Long> expected = List.of(1L, 2L, 3L);
            return Stream.of(
                    Arguments.of("1,2,3", expected),
                    Arguments.of("1,2,3,", expected),
                    Arguments.of("1:2:3", expected),
                    Arguments.of("1:2:3:", expected),
                    Arguments.of("1,2:3", expected),
                    Arguments.of("1,2:3,", expected)
            );
        }

        private static Stream<Arguments> provideStringsWithCustomDelimiter() {
            List<Long> expected = List.of(1L, 2L, 3L);
            return Stream.of(
                    Arguments.of("//.\\n1.2.3", expected),
                    Arguments.of("//.\\n1.2.3.", expected),
                    Arguments.of("//@\\n1@2@3", expected),
                    Arguments.of("//!\\n1!2!3", expected)
            );
        }


        private static Stream<Arguments> provideStringsWithNoDelimiter() {
            return Stream.of(
                    Arguments.of(" ", List.of()),
                    Arguments.of("\n", List.of()),
                    Arguments.of("\t", List.of()),
                    Arguments.of("", List.of()),
                    Arguments.of("3", List.of(3L)),
                    Arguments.of("//.\\n3", List.of(3L))
            );
        }

        private static Stream<Arguments> provideStringsWithError() {
            String expectedExceptionName = IllegalArgumentException.class.getSimpleName();
            return Stream.of(
                    Arguments.of("-1:1:2", expectedExceptionName),
                    Arguments.of("//.\\n-1.1.2", expectedExceptionName),
                    Arguments.of("9223372036854775808:1:2", expectedExceptionName),
                    Arguments.of("//.\\n9223372036854775808.1.2", expectedExceptionName),
                    Arguments.of("1:2@:3", expectedExceptionName),
                    Arguments.of("1:--2:3", expectedExceptionName),
                    Arguments.of("// \\n1 1 2", expectedExceptionName),
                    Arguments.of("//,\\n1,1,2", expectedExceptionName),
                    Arguments.of("//:\\n1:1:2", expectedExceptionName),
                    Arguments.of("//-\\n1-1-2", expectedExceptionName),
                    Arguments.of("//@!\\n1@!1@!2", expectedExceptionName)
            );
        }

        @ParameterizedTest(name = "문자열 \"{0}\"은(는) 리스트 {1}로 변환되어야한다.")
        @MethodSource("provideStringsWithCustomDelimiter")
        @DisplayName("[정상] 커스텀 구분자를 가지는 문자열을 받아, 구분자를 기준으로 분리한 숫자 리스트를 반환한다.")
        void testHappyPathWhenUsingCustomDelimiter(String input, List<Long> expected) {
            // when
            ArrayList<Long> parsedOperands = operandProcessor.parseOperands(input);

            // then
            Assertions.assertThat(parsedOperands).isEqualTo(expected);
        }

        @ParameterizedTest(name = "문자열 \"{0}\"은(는) 리스트 {1}로 변환되어야한다.")
        @MethodSource("provideStringsWithDefaultDelimiter")
        @DisplayName("[정상] 기본 구분자를 가지는 문자열을 받아, 구분자를 기준으로 분리한 숫자 리스트를 반환한다.")
        void testHappyPathWhenUsingDefaultDelimiter(String input, List<Long> expected) {
            // when
            ArrayList<Long> parsedOperands = operandProcessor.parseOperands(input);

            // then
            Assertions.assertThat(parsedOperands).isEqualTo(expected);
        }

        @ParameterizedTest(name = "문자열 \"{0}\"은(는) 리스트 {1}로 변환되어야한다.")
        @MethodSource("provideStringsWithNoDelimiter")
        @DisplayName("[예외] 구분자가 없는 문자열을 받아, 적절한 리스트를 반환한다.")
        void provideStringsWithNoDelimiter(String input, List<Long> expected) {
            // given
            if (input.isBlank()) {
                input = input.replaceAll(BLANK_SPACE, EMPTY_STRING);
            }

            // when
            ArrayList<Long> parsedOperands = operandProcessor.parseOperands(input);

            // then
            Assertions.assertThat(parsedOperands).isEqualTo(expected);
        }

        @ParameterizedTest(name = "문자열 \"{0}\"인 경우 {1} 예외가 발생해야한다.")
        @MethodSource("provideStringsWithError")
        @DisplayName("[예외] 허용하지 않는 문자를 입력한 경우, 예외가 발생한다.")
        void provideStringsWithError(String input, String expectedExceptionName) {
            // when, then
            assertThrows(IllegalArgumentException.class, () -> operandProcessor.parseOperands(input));
        }
    }
}
