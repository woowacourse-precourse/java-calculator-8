package calculator.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import calculator.common.ParseResultDto;
import calculator.utils.ExtractionUtil;
import java.util.Set;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class ExtractionUtilTest {
    @Test
    @DisplayName("헤더가 없으면 기본 구분자만 사용")
    void noHeader_usesDefaultDelimiters() {
        String input = "1,2:3";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("1,2:3", result.getBody().value());
        assertEquals(Set.of(":", ","), result.getDelimiters());
        assertEquals(",|:", unquoteRegex(result.getSplitRegex()));
    }

    @Test
    @DisplayName("빈 헤더(//\\n)면 기본 구분자만 사용")
    void emptyHeader_keepsDefaults() {
        String input = "//\n1,2:3";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("1,2:3", result.getBody().value());
        assertEquals(Set.of(",", ":"), result.getDelimiters());
    }

    @Test
    @DisplayName("헤더가 '@@@'이면 문자 단위로 '@' 한 개만 추가")
    void headerManySameChars_dedupToOne() {
        String input = "//@@@\n1@@@2@3";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("1@@@2@3", result.getBody().value());
        assertEquals(Set.of(",", ":", "@"), result.getDelimiters());
    }

    @Test
    @DisplayName("헤더에 공백(스페이스)이 오면 공백도 구분자")
    void headerSpace_isDelimiter() {
        String input = "// \n1 2  3";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("1 2  3", result.getBody().value());
        assertEquals(Set.of(",", ":", " "), result.getDelimiters());
    }

    @Test
    @DisplayName("헤더에 역슬래시와 'n'(리터럴 \\n)이 오면 '\\'와 'n'이 구분자로 추가(중복 제거)")
    void headerBackslashN_addsBackslashAndN() {
        String input = "//\\n\\n\n1\\n2\\n3";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("1\\n2\\n3", result.getBody().value());
        assertEquals(Set.of(",", ":", "\\", "n"), result.getDelimiters());
    }

    @Test
    @DisplayName("요청 케이스: '////\\n\\n'과 동등한 헤더를 만들어 '/', '\\', 'n' 세 개를 구분자로 추출")
    void headerSlashBackslashN_extractsSlashBackslashN() {

        String input = "///\\n/\n\n";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("\n", result.getBody().value());
        assertEquals(Set.of(",", ":", "/", "\\", "n"), result.getDelimiters());
    }

    @Test
    @DisplayName("헤더에 숫자가 하나라도 포함되면 예외")
    void headerContainsDigit_throws() {
        String input = "//1a\n1,2,3";
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ExtractionUtil.parse(input));
        assertTrue(ex.getMessage().contains("구분자로 숫자는 사용할 수 없습니다"));
    }

    @Test
    @DisplayName("//로 시작했으나 첫 개행이 없어 형식 불일치 → 예외")
    void malformedHeader_missingNewline_throws() {
        String input = "//@@@ 123"; // '\n' 없음
        assertThrows(IllegalArgumentException.class, () -> ExtractionUtil.parse(input));
    }

    private static String unquoteRegex(final String quoted) {
        // 예: "\Q,\E|\Q:\E" → ",|:"
        return quoted.replace("\\Q", "").replace("\\E", "");
    }
}
