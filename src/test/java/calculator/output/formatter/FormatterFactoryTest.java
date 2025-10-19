package calculator.output.formatter;

import static org.junit.jupiter.api.Assertions.assertEquals;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FormatterFactoryTest {

    @Test
    @DisplayName("포매터 개수는 총 2개이다.")
    void 포매터_개수_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        assertEquals(2, formatters.size());
    }

    @Test
    @DisplayName("첫 번째 포매터는 PlainTextFormatter이다.")
    void 첫_번째_포매터_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        assertEquals(PlainTextFormatter.class, formatters.get(0).getClass());
    }

    @Test
    @DisplayName("두 번째 포매터는 JsonResultFormatter이다.")
    void 두_번째_포매터_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        assertEquals(JsonResultFormatter.class, formatters.get(1).getClass());
    }

    @Test
    @DisplayName("반환된 리스트는 불변 리스트이다.")
    void 불변_리스트_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        try {
            formatters.add(new PlainTextFormatter());
        } catch (UnsupportedOperationException e) {
            return; // 예외가 발생하면 테스트 통과
        }
        throw new AssertionError("리스트가 불변이 아닙니다.");
    }

    @Test
    @DisplayName("모든 포매터들은 ResultFormatter 인터페이스를 구현한다.")
    void 인터페이스_구현_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        for (var formatter : formatters) {
            assertEquals(true, formatter instanceof ResultFormatter);
        }
    }

    @Test
    @DisplayName("PlainTextFomatter가 포함되어 있다.")
    void PlainTextFormatter_포함_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        boolean containsPlainTextFormatter = formatters.stream()
                .anyMatch(formatter -> formatter instanceof PlainTextFormatter);
        assertEquals(true, containsPlainTextFormatter);
    }

    @Test
    @DisplayName("JsonResultFormatter가 포함되어 있다.")
    void JsonResultFormatter_포함_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        boolean containsJsonResultFormatter = formatters.stream()
                .anyMatch(formatter -> formatter instanceof JsonResultFormatter);
        assertEquals(true, containsJsonResultFormatter);
    }

    @Test
    @DisplayName("매번 호출할 때마다 새로운 인스턴스를 반환한다.")
    void 새로운_인스턴스_반환_테스트() {
        var formatters1 = FormatterFactory.defaultFormatters();
        var formatters2 = FormatterFactory.defaultFormatters();

        assertEquals(false, formatters1 == formatters2);
        assertEquals(false, formatters1.get(0) == formatters2.get(0));
        assertEquals(false, formatters1.get(1) == formatters2.get(1));
    }

    @Test
    @DisplayName("디폴트 전략을 감지할 수 있다.")
    void 디폴트_전략_감지_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        String inputFormat = "default";

        boolean supportsPlainText = formatters.stream()
                .anyMatch(formatter -> formatter.supports(inputFormat));
        assertEquals(true, supportsPlainText);
    }

    @Test
    @DisplayName("JSON 전략을 감지할 수 있다.")
    void JSON_전략_감지_테스트() {
        var formatters = FormatterFactory.defaultFormatters();
        String inputFormat = "json";

        boolean supportsJson = formatters.stream()
                .anyMatch(formatter -> formatter.supports(inputFormat));
        assertEquals(true, supportsJson);
    }

}