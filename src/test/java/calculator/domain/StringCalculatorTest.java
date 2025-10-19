package calculator.domain;

import static calculator.constant.ErrorMessage.DELIMITER_CANNOT_BE_AT_EDGE;
import static calculator.constant.ErrorMessage.DELIMITER_CANNOT_BE_NUMBER;
import static calculator.constant.ErrorMessage.DELIMITER_NOT_FOUND;
import static calculator.constant.ErrorMessage.INVALID_DELIMITER_LENGTH;
import static calculator.constant.ErrorMessage.POSITIVE_NUMBER_ONLY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.stream.Stream;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

class StringCalculatorTest {

    @Nested
    class DefaultCase {

        @ParameterizedTest
        @ValueSource(strings = {"", " "})
        void 빈_문자열이거나_공백이면_0을_반환한다(String input) {
            // Act
            double result = calculate(input);

            // Assert
            assertThat(result).isEqualTo(0.0);
        }

        @ParameterizedTest
        @MethodSource("provideDefaultDelimiterSumCases")
        void 기본_구분자로_구분된_숫자의_합을_계산한다(String input, double expected) {
            // Act
            double result = calculate(input);

            // Assert
            assertThat(result).isEqualTo(expected);
        }

        @ParameterizedTest
        @ValueSource(strings = {"1,-2:3", "0,1:2", "1,2:a"})
        void 음수_0_숫자가_아닌_값이_포함되면_예외가_발생한다(String input) {
            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(POSITIVE_NUMBER_ONLY);
        }

        private static Stream<Arguments> provideDefaultDelimiterSumCases() {
            return Stream.of(
                    Arguments.of("1,2:3", 6.0),
                    Arguments.of("4:5", 9.0),
                    Arguments.of("10,20:30", 60.0)
            );
        }
    }

    @Nested
    class CustomDelimiterCase {

        @ParameterizedTest
        @MethodSource("provideCustomOnlyDelimiterSumCases")
        void 커스텀_구분자만_사용하여_합계를_계산한다(String input, double expected) {
            // Act
            double result = calculate(input);

            // Assert
            assertThat(result).isEqualTo(expected);
        }

        @ParameterizedTest
        @MethodSource("provideMixedDefaultAndCustomDelimiterSumCases")
        void 기본_구분자와_커스텀_구분자를_함께_사용하여_합계를_계산한다(String input, double expected) {
            // Act
            double result = calculate(input);

            // Assert
            assertThat(result).isEqualTo(expected);
        }

        @ParameterizedTest
        @ValueSource(strings = {"*", "+", "|", ".", "?", "^"})
        void 정규식_특수문자도_리터럴로_처리하여_계산한다(String special) {
            // Arrange
            String input = "//" + special + "\\n1" + special + "2" + special + "3";

            // Act
            double result = calculate(input);

            // Assert
            assertThat(result).isEqualTo(6.0);
        }

        private static Stream<Arguments> provideCustomOnlyDelimiterSumCases() {
            return Stream.of(
                    Arguments.of("//;\\n1;2;3", 6.0),
                    Arguments.of("///\\n4/5/6", 15.0),
                    Arguments.of("//,\\n7,8,9", 24.0)
            );
        }

        private static Stream<Arguments> provideMixedDefaultAndCustomDelimiterSumCases() {
            return Stream.of(
                    Arguments.of("//;\\n1;2,3:4", 10.0),
                    Arguments.of("///\\n1/2,3:4", 10.0),
                    Arguments.of("//|\\n1|2,3:4", 10.0)
            );
        }
    }

    @Nested
    class InvalidInputCase {

        @Test
        void 커스텀_구분자_문법인데_구분자가_없는_경우_예외가_발생한다() {
            // Arrange
            String input = "//\\n1,2";

            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(DELIMITER_NOT_FOUND);
        }

        @Test
        void 커스텀_구분자가_두글자_이상이면_예외가_발생한다() {
            // Arrange
            String input = "//;;\\n1;2;3";

            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(INVALID_DELIMITER_LENGTH);
        }

        @Test
        void 커스텀_구분자가_숫자이면_예외가_발생한다() {
            // Arrange
            String input = "//7\\n1,2,3";

            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(DELIMITER_CANNOT_BE_NUMBER);
        }

        @Test
        void 숫자가_아닌_문자가_본문에_포함되면_예외가_발생한다() {
            // Arrange
            String input = "1,a:3";

            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(POSITIVE_NUMBER_ONLY);
        }
    }

    @Nested
    class EdgeCase {

        @ParameterizedTest
        @ValueSource(strings = {"//;", "1,2//;", "\\n1;2"})
        void 커스텀_헤더_형식이_올바르지_않으면_예외가_발생한다(String input) {
            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @ParameterizedTest
        @ValueSource(strings = {"1,,2", "1,:2", "//|\n1|;2", "//-\n1--2"})
        void 구분자_사이에_숫자가_없으면_예외가_발생한다(String input) {
            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(POSITIVE_NUMBER_ONLY);
        }

        @ParameterizedTest
        @ValueSource(strings = {
                ",1,2",
                "1,2:",
                "//|\\n|1;2",
                "//|\\n1;2|",
                "//-\\n-1-2",
                "//-\\n1-2-"
        })
        void 구분자가_앞이나_뒤에_있으면_예외가_발생한다(String input) {
            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(DELIMITER_CANNOT_BE_AT_EDGE);
        }

        @ParameterizedTest
        @ValueSource(strings = {", : , : ", ",,,", ":::", " , : , ", ", "})
        void 본문이_공백과_구분자만으로_이뤄진_경우_예외가_발생한다(String input) {
            // Act & Assert
            assertThatThrownBy(() -> calculate(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(DELIMITER_CANNOT_BE_AT_EDGE);
        }
    }

    private double calculate(String input) {
        return new StringCalculator(input).sum();
    }
}
