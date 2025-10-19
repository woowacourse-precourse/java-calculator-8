package calculator.input.device;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.input.strategy.DelimiterStrategy;
import calculator.output.OutputDevice;
import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import calculator.parsing.RegexFactory;
import calculator.parsing.RegexRecord;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputDeviceTest {

    @Test
    @DisplayName("커스텀 구분자가 없는 경우 기본 ParseContext 생성")
    void 기본_ParseContext_생성_검증() {
        String input = "1,2,3";

        ParseContext context = new ParseContext(new InputRecord(input));

        assertThat(context.inputRecord().raw()).isEqualTo(input);
        assertThat(context.regexRecord()).isEqualTo(RegexFactory.getDefaultRegex());
    }

    @Test
    @DisplayName("빈 문자열 입력 처리 검증")
    void 빈_문자열_입력_처리_검증() {
        String input = "";

        ParseContext context = new ParseContext(new InputRecord(input));

        assertThat(context.inputRecord().raw()).isEmpty();
    }

    @Test
    @DisplayName("공백만 있는 입력 처리 검증")
    void 공백_입력_처리_검증() {
        String input = "   ";
        String trimmed = input.trim();

        ParseContext context = new ParseContext(new InputRecord(trimmed));

        assertThat(context.inputRecord().raw()).isEmpty();
    }

    @Test
    @DisplayName("InputDevice는 OutputDevice와 DelimiterStrategy에 의존한다")
    void InputDevice_의존성_검증() {
        OutputDevice outputDevice = new OutputDevice();
        DelimiterStrategy delimiterStrategy = new TestDelimiterStrategy();

        InputDevice device = new InputDevice(outputDevice, delimiterStrategy);

        assertThat(device).isNotNull();
    }

    @Test
    @DisplayName("InputRecord는 raw 문자열을 저장한다")
    void InputRecord_구조_검증() {
        String raw = "1,2,3,4,5";

        InputRecord record = new InputRecord(raw);

        assertThat(record.raw()).isEqualTo(raw);
    }

    @Test
    @DisplayName("RegexRecord는 regex 문자열을 저장한다")
    void RegexRecord_구조_검증() {
        String regex = "[,:]";

        RegexRecord record = new RegexRecord(regex);

        assertThat(record.regex()).isEqualTo(regex);
    }

    @Test
    @DisplayName("기본 RegexRecord는 쉼표와 콜론을 구분자로 사용한다")
    void 기본_RegexRecord_검증() {
        RegexRecord defaultRegex = RegexFactory.getDefaultRegex();

        assertThat(defaultRegex.regex()).isEqualTo(",|:");
    }

    // 테스트용 DelimiterStrategy 구현
    private static class TestDelimiterStrategy implements DelimiterStrategy {
        @Override
        public boolean hasCustomDelimiter(String input) {
            return input.startsWith("//");
        }

        @Override
        public ParseContext parse(String input) {
            return new ParseContext(new InputRecord(input));
        }
    }
}
