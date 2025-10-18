package calculator.input;

import static calculator.constant.ErrorMessage.DELIMITER_NOT_FOUND;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.stream.Stream;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.Arguments;
import org.junit.jupiter.params.provider.MethodSource;
import org.junit.jupiter.params.provider.ValueSource;

public class InputParserTest {

    @Nested
    class ExtractDelimiter {
        
        @ParameterizedTest
        @ValueSource(strings = {"1,2:3", " ", "1,2", ""})
        void 커스텀_구분자_문법이_없으면_빈_문자열을_반환한다(String input) {
            // Act
            String delimiter = InputParser.extractDelimiter(input);

            // Assert
            assertThat(delimiter).isEqualTo("");
        }

        @ParameterizedTest
        @MethodSource("provideValidDelimiterCases")
        void 올바른_커스텀_구분자_문법을_입력한_경우_해당_구분자를_반환한다(String input, String expected) {
            // Act
            String delimiter = InputParser.extractDelimiter(input);

            // Assert
            assertThat(delimiter).isEqualTo(expected);
        }

        private static Stream<Arguments> provideValidDelimiterCases() {
            return Stream.of(
                    Arguments.of("//;\\n1;2;3", ";"),
                    Arguments.of("//,\\n1,2", ","),
                    Arguments.of("//:\\n1:2:3", ":"),
                    Arguments.of("//|\\n1|2|3", "|"),
                    Arguments.of("//.\\n1.2.3", "."),
                    Arguments.of("// \\n1 2 3", " "),
                    Arguments.of("//!\\n1!2!3", "!"),
                    Arguments.of("//#\\n1#2#3", "#")
            );
        }

        @Test
        void 커스텀_구분자가_비어있으면_예외가_발생한다() {
            // Arrange
            String input = "//\\n1,2,3";

            // Act & Assert
            assertThatThrownBy(() -> InputParser.extractDelimiter(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage(DELIMITER_NOT_FOUND);
        }
    }

    @Nested
    class ExtractBody {

        @ParameterizedTest
        @ValueSource(strings = {"1,2:3", " ", "1,2", ""})
        void 커스텀_구분자_문법이_없으면_입력_전체를_본문으로_반환한다(String input) {
            // Act
            String body = InputParser.extractBody(input);
            
            // Assert
            assertThat(body).isEqualTo(input);
        }
        
        @ParameterizedTest
        @MethodSource("provideBodyCasesWithCustomDelimiter")
        void 커스텀_구분자_문법이_있으면_구분자_이후_본문만_반환한다(String input, String expected) {
            // Act
            String body = InputParser.extractBody(input);

            // Assert
            assertThat(body).isEqualTo(expected);
        }

        private static Stream<Arguments> provideBodyCasesWithCustomDelimiter() {
            return Stream.of(
                    Arguments.of("//;\\n1;2;3", "1;2;3"),
                    Arguments.of("//,\\n1,2", "1,2"),
                    Arguments.of("//:\\n1:2:3", "1:2:3"),
                    Arguments.of("//|\\n1|2|3", "1|2|3"),
                    Arguments.of("//.\\n1.2.3", "1.2.3"),
                    Arguments.of("// \\n1 2 3", "1 2 3"),
                    Arguments.of("//!\\n1!2!3", "1!2!3"),
                    Arguments.of("//#\\n1#2#3", "1#2#3")
            );
        }
    }
}
