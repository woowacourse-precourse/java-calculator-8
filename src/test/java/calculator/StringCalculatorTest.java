package calculator;

import static calculator.exception.ErrorMessages.INVALID_CUSTOM_DELIMITER;
import static calculator.exception.ErrorMessages.INVALID_CUSTOM_DELIMITER_FORMAT;
import static calculator.exception.ErrorMessages.INVALID_DELIMITER_SPLIT;
import static calculator.exception.ErrorMessages.NOT_A_NUMBER;
import static calculator.exception.ErrorMessages.OUT_OF_INTEGER;
import static calculator.exception.ErrorMessages.POSITIVE_NUMBER_ONLY;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.model.NumberParser;
import calculator.model.Numbers;
import calculator.model.Separator;
import calculator.model.SeparatorFactory;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

public class StringCalculatorTest {

    private Numbers parseWithSeparator(String input) {
        Separator separator = SeparatorFactory.createSeparator(input);
        return NumberParser.parse(input, separator);
    }

    @Nested
    @DisplayName("정상 입력 케이스")
    class ValidInputs {

        @Test
        void 기본_구분자_콤마() {
            Numbers numbers = parseWithSeparator("1,2,3");
            assertThat(numbers.sum()).isEqualTo(6);
        }

        @Test
        void 기본_구분자_콜론() {
            Numbers numbers = parseWithSeparator("1:2:3");
            assertThat(numbers.sum()).isEqualTo(6);
        }

        @Test
        void 커스텀_구분자_세미콜론() {
            Numbers numbers = parseWithSeparator("//;\n1;2");
            assertThat(numbers.sum()).isEqualTo(3);
        }

        @Test
        void 커스텀_구분자_파이프() {
            Numbers numbers = parseWithSeparator("//|\n4|5|6");
            assertThat(numbers.sum()).isEqualTo(15);
        }

        @Test
        void 빈_문자열_입력() {
            Numbers numbers = parseWithSeparator("");
            assertThat(numbers.sum()).isEqualTo(0);
        }

        @Test
        void null_입력() {
            Numbers numbers = parseWithSeparator(null);
            assertThat(numbers.sum()).isEqualTo(0);
        }
    }

    @Nested
    @DisplayName("예외 입력 케이스")
    class InvalidInputs {

        @Test
        void 음수_포함() {
            assertThatThrownBy(() -> parseWithSeparator("1,-2,3"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(POSITIVE_NUMBER_ONLY);
        }

        @Test
        void 숫자_아닌_값_포함() {
            assertThatThrownBy(() -> parseWithSeparator("1,a,3"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(NOT_A_NUMBER);
        }

        @Test
        void 정수_범위_초과() {
            assertThatThrownBy(() -> parseWithSeparator("1,2147483648"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(OUT_OF_INTEGER);
        }

        @Test
        void 구분자로_분리되지_않은_입력() {
            assertThatThrownBy(() -> parseWithSeparator("1::2"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_DELIMITER_SPLIT);
        }

        @Test
        void 커스텀_구분자_형식_잘못됨() {
            assertThatThrownBy(() -> parseWithSeparator("//;"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_CUSTOM_DELIMITER_FORMAT);
        }

        @Test
        void 구분자가_숫자인_경우() {
            assertThatThrownBy(() -> parseWithSeparator("//1\n1,2"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_CUSTOM_DELIMITER);
        }

        @Test
        void 구분자가_1글자_초과인_경우() {
            assertThatThrownBy(() -> parseWithSeparator("//!!\n1!!2"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_CUSTOM_DELIMITER);
        }
    }
}
