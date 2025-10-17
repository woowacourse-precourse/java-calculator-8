package calculator.domain.parse;

import static calculator.exception.error.ErrorMessage.INVALID_NUMBER_FORMAT;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.parse.dto.ParingResult;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("DelimiterParser에서 파싱된 '구분자 규칙'을 통해 '계산될 문자열'에서 숫자 리스트를 파싱하는 책임을 가진다.")
class NumberParserTest {

    private final NumberParser parser = new NumberParser();

    @Nested
    @DisplayName("정상 동작 테스트")
    class HappyPathTests {

        @Test
        @DisplayName("기본 구분자만 포함된 문자열이 들어올 때, 숫자 리스트를 반환한다.")
        void 기본구분자_포함_문자열() {
            //given
            String numbersText = "1,2:3";
            String delimiter = ",|:";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when
            List<Integer> result = parser.parse(paringResult);

            // then
            assertThat(result).containsExactly(1, 2, 3);
        }

        @Test
        @DisplayName("커스텀 구분자만 포함된 문자열이 들어올 때, 숫자 리스트를 반환한다.")
        void 커스텀구분자_포함_문자열() {
            // given
            String numbersText = "1;2;3";
            String delimiter = ",|:|;";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when
            List<Integer> result = parser.parse(paringResult);

            // then
            assertThat(result).containsExactly(1, 2, 3);
        }

        @Test
        @DisplayName("기본 구분자와 커스텀 구분자가 포함된 문자열이 들어올 때, 숫자 리스트를 반환한다.")
        void 기본구분자_커스텀구분자_포함_문자열() {
            // given
            String numbersText = "1,2:3;4";
            String delimiter = ",|:|;";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when
            List<Integer> result = parser.parse(paringResult);

            // then
            assertThat(result).containsExactly(1, 2, 3, 4);
        }

    }

    @Nested
    @DisplayName("예외 케이스 테스트")
    class EdgeCassTests {

        @Test
        @DisplayName("빈 문자열이 들어올 때, 비어있는 숫자 리스트를 반환한다")
        void 빈_문자열() {
            // given
            String numbersText = "";
            String delimiter = ",|:";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when
            List<Integer> result = parser.parse(paringResult);

            // then
            assertThat(result).isEmpty();
        }

        @Test
        @DisplayName("문자열의 마지막 문자가 숫자가 아닌 구분자일 때, 숫자 리스트를 반환한다.")
        void 문자열_마지막_문자_구분자() {
            // given
            String numbersText = "1,2:3,";
            String delimiter = ",|:";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when
            List<Integer> result = parser.parse(paringResult);

            // then
            assertThat(result).containsExactly(1, 2, 3);
        }

        @Test
        @DisplayName("음수가 포함된 문자열이 들어올 때, 음수가 포함된 숫자 리스트를 반환한다.")
        void 음수_포함_문자열() {
            // given
            String numbersText = "1,2:-3";
            String delimiter = ",|:";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when
            List<Integer> result = parser.parse(paringResult);

            // then
            assertThat(result).containsExactly(1, 2, -3);
        }

        @Test
        @DisplayName("연속된 구분자가 포함된 문자열이 들어올 때, 숫자 리스트를 반환한다.")
        void 연속된_구분자_포함_문자열() {
            // given
            String numbersText = "1,,2,3";
            String delimiter = ",|:";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when
            List<Integer> result = parser.parse(paringResult);

            // then
            assertThat(result).containsExactly(1, 2, 3);
        }

        @Test
        @DisplayName("공백이 포함된 문자열이 들어왔을 때, 숫자 리스트를 반환한다.")
        void 공백_포함_문자열() {
            // given
            String numbersText = "1 , 2 : 3,";
            String delimiter = ",|:";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when
            List<Integer> result = parser.parse(paringResult);

            // then
            assertThat(result).containsExactly(1, 2, 3);
        }

        @Test
        @DisplayName("구분자 규칙에 벗어난 문자가 존재하는 문자열이 들어올 때, 예외가 발생된다.")
        void 구분자규칙_벗어난_문자_포함_문자열() {
            // given
            String numbersText = "1k2:3";
            String delimiter = ",|:";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when & then
            assertThatThrownBy(() -> parser.parse(paringResult))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_NUMBER_FORMAT.getMessage());
        }

        @Test
        @DisplayName("양의 실수가 포함된 문자열이 들어올 때, 예외가 발생된다.")
        void 양의_실수_포함_문자열() {
            // given
            String numbersText = "1.3,2:3";
            String delimiter = ",|:";
            ParingResult paringResult = new ParingResult(delimiter, numbersText);

            // when & then
            assertThatThrownBy(() -> parser.parse(paringResult))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_NUMBER_FORMAT.getMessage());
        }
    }
}
