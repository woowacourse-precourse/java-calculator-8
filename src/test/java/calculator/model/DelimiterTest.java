package calculator.model;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.List;
import java.util.Optional;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

class DelimiterTest {

    private Delimiter delimiter;

    @BeforeEach
    void setUp() {
        delimiter = new Delimiter();
    }

    @Nested
    @DisplayName("extractCalculatePart 메소드 테스트")
    class extractCalculatePartTest {

        @Test
        @DisplayName("커스텀 구분자가 없으면 전체 문자열을 반환한다.")
        void shouldReturnWholeStringWhenNoCustomDelimiter() {
            // given
            String expression = "1,2,3";

            // when
            String result = delimiter.extractCalculatePart(expression);

            // then
            assertThat(result).isEqualTo("1,2,3");
        }

        @Test
        @DisplayName("커스텀 구분자가 존재하면 계산 부분만 반환한다.")
        void shouldReturnCalculatePartWhenInputHasCustomDelimiter() {
            // given
            String expression = "//;\\n1;2;3";

            // when
            String result = delimiter.extractCalculatePart(expression);

            // then
            assertThat(result).isEqualTo("1;2;3");
        }
    }

    @Nested
    @DisplayName("extractCustomDelimiter 메소드 테스트")
    class extractCustomDelimiterTest {

        @Test
        @DisplayName("단일 커스텀 구분자를 추출한다.")
        void shouldExtractDelimiterWhenSingleCharacterCustomDelimiter() {
            // given
            String expression = "//;\\n1;2;3";

            // when
            Optional<String> result = delimiter.extractCustomDelimiter(expression);

            // then
            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(";");
        }

        @Test
        @DisplayName("다중 커스텀 구분자를 추출한다.")
        void shouldExtractDelimiterWhenMultiCharacterCustomDelimiter() {
            // given
            String expression = "//;;\\n1;;2;;3";

            // when
            Optional<String> result = delimiter.extractCustomDelimiter(expression);

            // then
            assertThat(result).isPresent();
            assertThat(result.get()).isEqualTo(";;");
        }

        @Test
        @DisplayName("시작 구분자만 존재하면 예외를 던진다.")
        void shouldThrowExceptionWhenOnlyStartDelimiter() {
            // given
            String expression = "//1;2;3";

            // when
            // then
            assertThatThrownBy(() -> delimiter.extractCustomDelimiter(expression))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("종료 구분자만 존재하면 예외를 던진다.")
        void shouldThrowExceptionWhenOnlyEndDelimiter() {
            // given
            String expression = "\\n1;2;3";

            // when
            // then
            assertThatThrownBy(() -> delimiter.extractCustomDelimiter(expression))
                    .isInstanceOf(IllegalArgumentException.class);
        }

        @Test
        @DisplayName("구분자 순서가 잘못되면 예외를 던진다.")
        void shouldThrowExceptionWhenDelimiterOrderIsWrong() {
            // given
            String expression = "\\n//1;2;3";

            // when
            // then
            assertThatThrownBy(() -> delimiter.extractCustomDelimiter(expression))
                    .isInstanceOf(IllegalArgumentException.class);
        }
    }

    @Nested
    @DisplayName("split 메소드 테스트")
    class splitTest {

        @Test
        @DisplayName("커스텀 구분자가 존재할때 커스텀 구분자도 포함해서 표현식을 분리한다.")
        void shouldSplitExpressionWhenCustomDelimiterExists() {
            // given
            String expression = "1;2,3:4";
            String customDelimiter = ";";

            // when
            List<String> split = delimiter.split(expression, customDelimiter);

            // then
            assertThat(split).hasSize(4);
            assertThat(split).containsExactly("1", "2", "3", "4");
        }

        @Test
        @DisplayName("커스텀 구분자가 존재하지 않을때 기본 구분자로만 표현식을 분리한다.")
        void shouldSplitExpressionWhenCustomDelimiterDoesNotExist() {
            // given
            String expression = "2,3:4";
            String customDelimiter = "";

            // when
            List<String> split = delimiter.split(expression, customDelimiter);

            // then
            assertThat(split).hasSize(3);
            assertThat(split).containsExactly("2", "3", "4");
        }
    }

}
