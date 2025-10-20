package calculator.parser;

import calculator.dto.Delimiters;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;
import java.util.HashSet;

import static org.assertj.core.api.Assertions.assertThat;

class CustomParserTest {

    private final CustomParser customParser = new CustomParser();

    @Test
    @DisplayName("[SUCCESS] 입력값이 커스텀 구분자 지정 문자(//)로 시작하는 경우, 커스텀 구분자가 추가로 등록된다")
    void input_start_with_custom() {
        // given
        Delimiters delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        String input = "//^\\n12:41,85^7";

        // when
        String[] result = customParser.parse(delimiters, input);

        // then
        assertThat(delimiters.getDelimiterToRegex()).contains("^", ":", ",");
        Assertions.assertArrayEquals(new String[]{"12", "41", "85", "7"}, result);
    }

    @Test
    @DisplayName("[SUCCESS] 띄어쓰기(' ')도 커스텀 구분자가 될 수 있다.")
    void space_can_be_delimiter() {
        // given
        Delimiters delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        String input = "// \\n12 41 85 7";

        // when
        String[] result = customParser.parse(delimiters, input);

        // then
        assertThat(delimiters.getDelimiterToRegex()).contains(" ", ":", ",");
        Assertions.assertArrayEquals(new String[]{"12", "41", "85", "7"}, result);
    }

    @Test
    @DisplayName("[SUCCESS] 쉼표(,) 또는 콜론(:)이 온 경우, 예외가 발생하지 않는다")
    void comma_or_colon_should_not_throw_exception() {
        // given
        Delimiters delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        String input = "//,\\n124,12:75,92";

        // when
        String[] result = customParser.parse(delimiters, input);

        // then
        assertThat(delimiters.getDelimiterToRegex()).contains(":", ",");
        Assertions.assertArrayEquals(new String[]{"124", "12", "75", "92"}, result);
    }

    @Test
    @DisplayName("[SUCCESS] 입력값이 blank인 경우, 0을 반환한다.")
    void input_blank() {
        // given
        Delimiters delimiters = new Delimiters(new HashSet<>(Arrays.asList(",", ":")));
        String input = "//}\\n ";

        // when
        String[] result = customParser.parse(delimiters, input);

        // then
        Assertions.assertArrayEquals(new String[]{"0"}, result);
    }
}