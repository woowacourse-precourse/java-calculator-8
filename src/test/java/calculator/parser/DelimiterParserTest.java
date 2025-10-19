package calculator.parser;

import static org.junit.jupiter.api.Assertions.assertEquals;

import java.util.List;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class DelimiterParserTest {
    private final DelimiterParser parser = new DelimiterParser();

    @Test
    @DisplayName("쉼표로 분리한다: 1,2 -> [1, 2]")
    void 기본1_콤마로_분리() {
        List<String> tokens = parser.split("1,2");
        assertEquals(List.of("1", "2"), tokens);
    }

    @Test
    @DisplayName("콜론으로 분리한다: 1:2:3 -> [1, 2, 3]")
    void 기본2_콜론으로_분리() {
        List<String> tokens = parser.split("1:2:3");
        assertEquals(List.of("1", "2", "3"), tokens);
    }

    @Test
    @DisplayName("쉼표+콜론 혼합 분리: 1,2:3 -> [1, 2, 3]")
    void 콤마와_콜론_혼합_분리() {
        List<String> tokens = parser.split("1,2:3");
        assertEquals(List.of("1", "2", "3"), tokens);
    }

    @Test
    @DisplayName("빈/공백 입력은 빈 리스트 반환")
    void 빈_공백_문자열은_빈_리스트로_반환() {
        assertEquals(List.of(), parser.split(""));
        assertEquals(List.of(), parser.split("   "));
    }

    @Test
    @DisplayName("빈/공백이 중간에 섞여 있는 입력은 빈 리스트를 포함하여 반환")
    void 공백_콤마_콜론_혼합_케이스_분리() {
        assertEquals(List.of("", "1", "2", "", "3", ""), parser.split(" ,1,2: :3, "));
    }

    @Test
    @DisplayName("토큰의 공백을 티리밍한 리스트 반환")
    void 숫자_공백_트리밍() {
        List<String> tokens = parser.split(" 1 ,  2 : 3 ");
        assertEquals(List.of("1", "2", "3"), tokens);
    }

    @Test
    @DisplayName("잘못된 커스텀 헤더 형식: \\n 또는 \\\\n 이 없는 경우 예외 발생")
    void 잘못된_커스텀_헤더_형식() {
        IllegalArgumentException e = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> parser.splitAllowMixing("//;\r1;2")
        );
        Assertions.assertTrue(
                e.getMessage().contains("커스텀 구분자 헤더 형식이 올바르지 않습니다")
        );
    }

    @Test
    @DisplayName("커스텀 구분자가 단일 문자가 아닐 경우 예외 발생")
    void 커스텀_구분자_단일문자_아닐때_예외() {
        IllegalArgumentException e = Assertions.assertThrows(
                IllegalArgumentException.class,
                () -> parser.splitAllowMixing("//$;\n1;2;3")
        );
        Assertions.assertTrue(
                e.getMessage().contains("커스텀 구분자는 단일 문자여야 합니다")
        );
    }

    @Test
    @DisplayName("정상 커스텀 구분자 입력은 예외 없이 토큰 분리")
    void 정상_커스텀_헤더는_예외없음() {
        List<String> tokens = parser.splitAllowMixing("//;\n1;2;3");
        assertEquals(List.of("1", "2", "3"), tokens);
    }

}