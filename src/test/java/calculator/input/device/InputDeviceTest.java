package calculator.input.device;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.input.metadata.InputMetadata;
import calculator.input.metadata.MetadataExtractor;
import calculator.input.strategy.DelimiterStrategy;
import calculator.output.device.OutputDevice;
import calculator.output.formatter.FormatterRegistry;
import calculator.parsing.InputRecord;
import calculator.parsing.ParseContext;
import calculator.parsing.RegexFactory;
import calculator.parsing.RegexRecord;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class InputDeviceTest {

    @Test
    @DisplayName("메타데이터 추출 로직이 올바르게 동작함을 검증")
    void 메타데이터_추출_동작_검증() {
        String input = "1,2,3;meta(op=+,format=json)";

        InputMetadata metadata = MetadataExtractor.extract(input);
        String cleaned = MetadataExtractor.strip(input);

        assertThat(metadata.operator()).isEqualTo("+");
        assertThat(metadata.format()).isEqualTo("json");
        assertThat(cleaned).isEqualTo("1,2,3");
    }

    @Test
    @DisplayName("커스텀 구분자가 없는 경우 기본 ParseContext 생성")
    void 기본_ParseContext_생성_검증() {
        String input = "1,2,3";

        ParseContext context = new ParseContext(new InputRecord(input));

        assertThat(context.inputRecord().raw()).isEqualTo(input);
        assertThat(context.regexRecord()).isEqualTo(RegexFactory.getDefaultRegex());
        assertThat(context.inputMetadata().operator()).isEqualTo("+");
        assertThat(context.inputMetadata().format()).isEqualTo("default");
    }

    @Test
    @DisplayName("메타데이터와 함께 ParseContext 생성")
    void 메타데이터_포함_ParseContext_생성_검증() {
        String input = "//;\\n1;2;3;meta(op=*,format=json)";
        String cleaned = MetadataExtractor.strip(input);
        InputMetadata metadata = MetadataExtractor.extract(input);

        ParseContext context = new ParseContext(new InputRecord(cleaned), metadata);

        assertThat(metadata.operator()).isEqualTo("*");
        assertThat(metadata.format()).isEqualTo("json");
        assertThat(context.inputRecord().raw()).contains("1;2;3");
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
    @DisplayName("특수문자가 포함된 메타데이터 처리 검증")
    void 특수문자_메타데이터_처리_검증() {
        String input = "1,2,3;meta(op=+,format=json)";

        InputMetadata metadata = MetadataExtractor.extract(input);
        String cleaned = MetadataExtractor.strip(input);

        assertThat(cleaned).isEqualTo("1,2,3");
        assertThat(metadata.format()).isEqualTo("json");
    }

    @Test
    @DisplayName("여러 메타데이터 파라미터 처리 검증")
    void 여러_메타데이터_파라미터_처리_검증() {
        String input = "10,20,30;meta(op=-,format=json)";

        InputMetadata metadata = MetadataExtractor.extract(input);
        String cleaned = MetadataExtractor.strip(input);

        assertThat(metadata.operator()).isEqualTo("-");
        assertThat(metadata.format()).isEqualTo("json");
        assertThat(cleaned).isEqualTo("10,20,30");
    }

    @Test
    @DisplayName("InputDevice는 OutputDevice와 DelimiterStrategy에 의존한다")
    void InputDevice_의존성_검증() {
        OutputDevice outputDevice = new OutputDevice(new FormatterRegistry());
        DelimiterStrategy delimiterStrategy = new TestDelimiterStrategy();

        InputDevice device = new InputDevice(outputDevice, delimiterStrategy);

        assertThat(device).isNotNull();
    }

    @Test
    @DisplayName("ParseContext는 InputRecord, RegexRecord, InputMetadata를 포함한다")
    void ParseContext_구조_검증() {
        InputRecord inputRecord = new InputRecord("1,2,3");
        RegexRecord regexRecord = RegexFactory.getDefaultRegex();
        InputMetadata metadata = new InputMetadata("+", "default");

        ParseContext context = new ParseContext(inputRecord, regexRecord, metadata);

        assertThat(context.inputRecord()).isEqualTo(inputRecord);
        assertThat(context.regexRecord()).isEqualTo(regexRecord);
        assertThat(context.inputMetadata()).isEqualTo(metadata);
    }

    @Test
    @DisplayName("ParseContext 생성자 오버로딩 검증")
    void ParseContext_생성자_오버로딩_검증() {
        InputRecord inputRecord = new InputRecord("test");

        ParseContext context1 = new ParseContext(inputRecord);
        ParseContext context2 = new ParseContext(inputRecord, new InputMetadata("*", "json"));
        ParseContext context3 = new ParseContext(inputRecord, new RegexRecord(","));

        assertThat(context1.inputMetadata().operator()).isEqualTo("+");
        assertThat(context2.inputMetadata().operator()).isEqualTo("*");
        assertThat(context3.regexRecord().regex()).isEqualTo(",");
    }

    @Test
    @DisplayName("메타데이터 없는 입력은 기본값을 사용한다")
    void 메타데이터_없는_입력_기본값_검증() {
        String input = "1,2,3";

        InputMetadata metadata = MetadataExtractor.extract(input);

        assertThat(metadata.operator()).isEqualTo("+");
        assertThat(metadata.format()).isEqualTo("default");
    }

    @Test
    @DisplayName("메타데이터 strip은 메타데이터를 제거한다")
    void 메타데이터_strip_검증() {
        String input = "100,200;meta(op=*,format=xml)";

        String cleaned = MetadataExtractor.strip(input);

        assertThat(cleaned).isEqualTo("100,200");
        assertThat(cleaned).doesNotContain("meta");
    }

    @Test
    @DisplayName("다양한 연산자 메타데이터 처리 검증")
    void 다양한_연산자_메타데이터_검증() {
        String input1 = "1;meta(op=+)";
        String input2 = "1;meta(op=-)";
        String input3 = "1;meta(op=*)";
        String input4 = "1;meta(op=/)";

        InputMetadata metadata1 = MetadataExtractor.extract(input1);
        InputMetadata metadata2 = MetadataExtractor.extract(input2);
        InputMetadata metadata3 = MetadataExtractor.extract(input3);
        InputMetadata metadata4 = MetadataExtractor.extract(input4);

        assertThat(metadata1.operator()).isEqualTo("+");
        assertThat(metadata2.operator()).isEqualTo("-");
        assertThat(metadata3.operator()).isEqualTo("*");
        assertThat(metadata4.operator()).isEqualTo("/");
    }

    @Test
    @DisplayName("다양한 포맷 메타데이터 처리 검증")
    void 다양한_포맷_메타데이터_검증() {
        String input1 = "1;meta(format=json)";
        String input2 = "1;meta(format=xml)";
        String input3 = "1;meta(format=default)";

        InputMetadata metadata1 = MetadataExtractor.extract(input1);
        InputMetadata metadata2 = MetadataExtractor.extract(input2);
        InputMetadata metadata3 = MetadataExtractor.extract(input3);

        assertThat(metadata1.format()).isEqualTo("json");
        assertThat(metadata2.format()).isEqualTo("xml");
        assertThat(metadata3.format()).isEqualTo("default");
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
