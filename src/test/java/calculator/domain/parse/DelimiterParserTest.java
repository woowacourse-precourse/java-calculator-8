package calculator.domain.parse;

import static calculator.exception.error.ErrorMessage.INVALID_CUSTOM_DELIMITER_REGISTRATION;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.parse.dto.ParingResult;
import java.util.regex.Pattern;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
import org.junit.jupiter.api.Test;

@DisplayName("문자열에서 '구분자 규칙'과 '숫자 부분'을 분리하는 책임을 가진다.")
class DelimiterParserTest {

    private final DelimiterParser parser = new DelimiterParser();

    @Nested
    @DisplayName("정상 동작 테스트")
    class HappyPathTests {

        @Test
        @DisplayName("기본 구분자만 포함된 문자열이 들어올 때, 기본 구분자 규칙과 원본 문자열을 반환한다.")
        void 기본구분자_포함_문자열() {
            // given
            String input = "1,2:3";

            // when
            ParingResult result = parser.parse(input);

            // then
            assertThat(result).isEqualTo(new ParingResult(",|:", "1,2:3"));
        }

        @Test
        @DisplayName("커스텀 구분자만 포함된 문자열이 들어올 때, 기본 구분자&커스텀 구분자 규칙과 숫자 부분 문자열을 반환한다.")
        void 커스텀구분자_포함_문자열() {
            // given
            String input = "//;\\n1;2;3";

            // when
            ParingResult result = parser.parse(input);

            // then
            assertThat(result).isEqualTo(new ParingResult(",|:" + "|" + Pattern.quote(";"), "1;2;3"));
        }

        @Test
        @DisplayName("기본 구분자와 커스텀 구분자가 포함된 문자열이 들어올 때, 기본 구분자&커스텀 구분자 규칙과 숫자 부분 문자열을 반환한다.")
        void 기본구분자_커스텀구분자_포함_문자열() {
            // given
            String input = "//;\\n1,2:3;4";

            // when
            ParingResult result = parser.parse(input);

            // then
            assertThat(result).isEqualTo(new ParingResult(",|:" + "|" + Pattern.quote(";"), "1,2:3;4"));
        }
    }

    @Nested
    @DisplayName("예외 및 엣지 케이스 테스트")
    class EdgeCassTests {

        @Test
        @DisplayName("빈 문자열이 들어올 때, 기본 구분자 규칙과 빈 문자열을 반환된다.")
        void 빈_문자열() {
            // given
            String input = "";

            // when
            ParingResult result = parser.parse(input);

            // then
            assertThat(result).isEqualTo(new ParingResult(",|:", ""));
        }

        @Test
        @DisplayName("커스텀 구분자가 잘못된 위치에 들어올 때, 예외가 발생한다.")
        void 잘못된_위치_커스텀구분자_포함_문자열() {
            // given
            String input = "1;2;3//;\\n";

            // when & then
            assertThatThrownBy(() -> parser.parse(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_CUSTOM_DELIMITER_REGISTRATION.getMessage());
        }

        @Test
        @DisplayName("커스텀 구분자가 1번 초과로 들어올 때, 예외가 발생한다.")
        void 커스텀구분자_1번_초과_포함_문자열() {
            // given
            String input = "//;\\n//;\\n1;2;3";

            // when & then
            assertThatThrownBy(() -> parser.parse(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_CUSTOM_DELIMITER_REGISTRATION.getMessage());
        }

        @Test
        @DisplayName("커스텀 구분자 없이 숫자 외의 문자가 존재할 때, 예외가 발생한다.")
        void 커스텀구분자_없는_문자_포함_문자열() {
            // given
            String input = "1;2;3";

            // when & then
            assertThatThrownBy(() -> parser.parse(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_CUSTOM_DELIMITER_REGISTRATION.getMessage());
        }

        @Test
        @DisplayName("커스텀 구분자로 기본 구분자가 들어올 때, 기본 구분자 규칙과 숫자 부분 문자열을 반환한다.")
        void 커스텀구분자가_기본구분자_문자열() {
            // given
            String input = "//,\\n1,2,3";

            // when
            ParingResult result = parser.parse(input);

            // then
            assertThat(result).isEqualTo(new ParingResult(",|:", "1,2,3"));
        }

        @Test
        @DisplayName("공백이 포함된 문자열이 들어올 때, 기본 구분자 규칙과 숫자 부분 문자열을 반환한다.")
        void 공백_포함_문자열() {
            // given
            String input = "1, 2, 3";

            // when
            ParingResult result = parser.parse(input);

            // then
            assertThat(result).isEqualTo(new ParingResult(",|:", "1, 2, 3"));
        }

        @Test
        @DisplayName("공백과 중복 구분자가 포함된 문자열이 들어올 때, 기본 구분자 규칙과 숫자 부분 문자열을 반환한다.")
        void 공백_중복구분자_포함_문자열() {
            // given
            String input = "1,, 2, , 3";

            // when
            ParingResult result = parser.parse(input);

            // then
            assertThat(result).isEqualTo(new ParingResult(",|:", "1,, 2, , 3"));
        }

        @Test
        @DisplayName("커스텀 구분자로 숫자가 들어올 때, 예외가 발생한다.")
        void 커스텀구분자가_숫자_문자열() {
            // given
            String input = "//3\\n1,2,3";

            // when & then
            assertThatThrownBy(() -> parser.parse(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_CUSTOM_DELIMITER_REGISTRATION.getMessage());
        }

        @Test
        @DisplayName("커스텀 구분자로 '/'가 들어올 때, 예외가 발생한다.")
        void 커스텀구분자가_슬래시_문자열() {
            // given
            String input = "///\\n1/2/3";

            // when & then
            assertThatThrownBy(() -> parser.parse(input))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessageContaining(INVALID_CUSTOM_DELIMITER_REGISTRATION.getMessage());
        }
    }

}