package calculator.parser;

import calculator.dto.Delimiters;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;

class DefaultParserTest {

    private final DefaultParser defaultParser = new DefaultParser();

    @Test
    @DisplayName("[SUCCESS] 입력값이 숫자로 시작하는 경우, 정상적으로 파싱한다.")
    void input_start_with_number() {
        // given
        Delimiters delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        String input = "1:23,345";

        // when
        String[] result = defaultParser.parse(delimiters, input);

        // then
        Assertions.assertArrayEquals(new String[]{"1", "23", "345"}, result);
    }

    @Test
    @DisplayName("[SUCCESS] 입력값이 기본 구분자로 시작하는 경우, 기본 구분자로 정상 파싱한다")
    void input_start_with_delimiter() {
        // given
        Delimiters delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        String input = ":1:23,345";

        // when
        String[] result = defaultParser.parse(delimiters, input);

        // then
        Assertions.assertArrayEquals(new String[]{"", "1", "23", "345"}, result);
    }

    @Test
    @DisplayName("[SUCCESS] 입력값이 empty인 경우, 0을 반환한다.")
    void input_blank() {
        // given
        Delimiters delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        String input = "";

        // when
        String[] result = defaultParser.parse(delimiters, input);

        // then
        Assertions.assertArrayEquals(new String[]{"0"}, result);
    }
}