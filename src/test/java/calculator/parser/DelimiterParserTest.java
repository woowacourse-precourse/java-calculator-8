package calculator.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterParserTest {
    private final DelimiterParser parser = new DelimiterParser();

    @Test
    @DisplayName("쉼표로 분리한다: 1,2 -> [1, 2]")
    void split_byComma() {
        List<String> tokens = parser.split("1,2");
        assertEquals(List.of("1", "2"), tokens);
    }

    @Test
    @DisplayName("콜론으로 분리한다: 1:2:3 -> [1, 2, 3]")
    void split_byColon() {
        List<String> tokens = parser.split("1:2:3");
        assertEquals(List.of("1", "2", "3"), tokens);
    }

    @Test
    @DisplayName("쉼표+콜론 혼합 분리: 1,2:3 -> [1, 2, 3]")
    void split_byCommaAndColon() {
        List<String> tokens = parser.split("1,2:3");
        assertEquals(List.of("1", "2", "3"), tokens);
    }

    @Test
    @DisplayName("빈/공백 입력은 빈 리스트 반환")
    void split_emptyOrBlank_returnsEmptyList() {
        assertEquals(List.of(), parser.split(""));
        assertEquals(List.of(), parser.split("   "));
    }

    @Test
    @DisplayName("빈/공백이 중간에 섞여 있는 입력은 빈 리스트를 포함하여 반환")
    void split_mixed_emptyOrBlank_returnsMixedEmptyList() {
        assertEquals(List.of("", "1", "2", "", "3", ""), parser.split(" ,1,2: :3, "));
    }

    @Test
    @DisplayName("토큰의 공백을 티리밍한 리스트 반환")
    void split_preservesWhitespaces() {
        List<String> tokens = parser.split(" 1 ,  2 : 3 ");
        // 구분자만 제거되고 공백은 유지되어야 한다
        assertEquals(List.of("1", "2", "3"), tokens);
    }
}