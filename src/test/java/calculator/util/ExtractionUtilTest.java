package calculator.util;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

import calculator.dto.ParseResultDto;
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
        // 헤더 종료 토큰은 리터럴 \n 이어야 함
        String input = "//\\n1,2:3";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("1,2:3", result.getBody().value());
        assertEquals(Set.of(",", ":"), result.getDelimiters());
    }

    @Test
    @DisplayName("헤더가 '@@@'이면 문자 단위로 '@' 한 개만 추가")
    void headerManySameChars_dedupToOne() {
        String input = "//@@@\\n1@@@2@3";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("1@@@2@3", result.getBody().value());
        assertEquals(Set.of(",", ":", "@"), result.getDelimiters());
    }

    @Test
    @DisplayName("헤더에 공백(스페이스)이 오면 공백도 구분자")
    void headerSpace_isDelimiter() {
        String input = "// \\n1 2  3";

        ParseResultDto result = ExtractionUtil.parse(input);

        assertEquals("1 2  3", result.getBody().value());
        assertEquals(Set.of(",", ":", " "), result.getDelimiters());
    }

    @Test
    @DisplayName("헤더에 숫자가 하나라도 포함되면 예외")
    void headerContainsDigit_throws() {
        String input = "//1a\\n1,2,3";
        IllegalArgumentException ex = assertThrows(IllegalArgumentException.class,
                () -> ExtractionUtil.parse(input));
        assertTrue(ex.getMessage().contains("구분자로 숫자는 사용할 수 없습니다"));
    }

    @Test
    @DisplayName("//로 시작했으나 리터럴 \\n이 없어 형식 불일치 → 예외")
    void malformedHeader_missingLiteralBackslashN_throws() {
        String input = "//@@@ 123"; // 리터럴 \n 없음
        assertThrows(IllegalArgumentException.class, () -> ExtractionUtil.parse(input));
    }

    private static String unquoteRegex(final String quoted) {
        // 예: "\Q,\E|\Q:\E" → ",|:"
        return quoted.replace("\\Q", "").replace("\\E", "");
    }
}
