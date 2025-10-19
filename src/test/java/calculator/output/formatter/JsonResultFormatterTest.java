package calculator.output.formatter;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class JsonResultFormatterTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private JsonResultFormatter formatter;

    @BeforeEach
    void setup() {
        formatter = new JsonResultFormatter();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("json 포맷을 지원한다")
    void json_포맷_지원_테스트() {
        boolean supports = formatter.supports("json");

        assertThat(supports).isTrue();
    }

    @Test
    @DisplayName("대소문자 구분 없이 json을 지원한다")
    void 대소문자_무관_json_지원_테스트() {
        assertThat(formatter.supports("JSON")).isTrue();
        assertThat(formatter.supports("Json")).isTrue();
        assertThat(formatter.supports("json")).isTrue();
    }

    @Test
    @DisplayName("대소문자 구분 없이 json을 지원한다")
    void 공백포함_json_지원_테스트() {
        assertThat(formatter.supports(" JSON ")).isTrue();
        assertThat(formatter.supports("Json ")).isTrue();
        assertThat(formatter.supports("  json")).isTrue();
    }

    @Test
    @DisplayName("default 포맷은 지원하지 않는다")
    void default_포맷_미지원_테스트() {
        boolean supports = formatter.supports("default");

        assertThat(supports).isFalse();
    }

    @Test
    @DisplayName("빈 문자열은 지원하지 않는다")
    void 빈_문자열_미지원_테스트() {
        boolean supports = formatter.supports("");

        assertThat(supports).isFalse();
    }

    @Test
    @DisplayName("알 수 없는 포맷은 지원하지 않는다")
    void 알수없는_포맷_미지원_테스트() {
        assertThat(formatter.supports("xml")).isFalse();
        assertThat(formatter.supports("csv")).isFalse();
        assertThat(formatter.supports("unknown")).isFalse();
    }

    @Test
    @DisplayName("양수를 JSON 형식으로 출력한다")
    void 양수_JSON_출력_테스트() {
        formatter.printResult(10);

        String output = outputStream.toString();
        assertThat(output).contains("\"결과\"");
        assertThat(output).contains("10");
    }

    @Test
    @DisplayName("0을 JSON 형식으로 출력한다")
    void 영_JSON_출력_테스트() {
        formatter.printResult(0);

        String output = outputStream.toString();
        assertThat(output).contains("\"결과\"");
        assertThat(output).contains("0");
    }

    @Test
    @DisplayName("음수를 JSON 형식으로 출력한다")
    void 음수_JSON_출력_테스트() {
        formatter.printResult(-5);

        String output = outputStream.toString();
        assertThat(output).contains("\"결과\"");
        assertThat(output).contains("-5");
    }

    @Test
    @DisplayName("큰 숫자를 JSON 형식으로 출력한다")
    void 큰_숫자_JSON_출력_테스트() {
        formatter.printResult(999999);

        String output = outputStream.toString();
        assertThat(output).contains("\"결과\"");
        assertThat(output).contains("999999");
    }

    @Test
    @DisplayName("결과 출력은 새 줄로 끝난다")
    void 결과_출력_새줄_테스트() {
        formatter.printResult(42);

        String output = outputStream.toString();
        assertThat(output).endsWith("\n");
    }

    @Test
    @DisplayName("여러 번 출력할 수 있다")
    void 재사용_가능_테스트() {
        formatter.printResult(1);
        formatter.printResult(2);
        formatter.printResult(3);

        String output = outputStream.toString();
        assertThat(output).contains("1");
        assertThat(output).contains("2");
        assertThat(output).contains("3");
    }

    @Test
    @DisplayName("JSON 출력 형식이 정확히 일치한다")
    void JSON_출력_형식_정확성_테스트() {
        formatter.printResult(100);

        String output = outputStream.toString().trim();
        assertThat(output).isEqualTo("{ \"결과\": 100 }");
    }

    @Test
    @DisplayName("JSON 출력에 중괄호가 포함된다")
    void JSON_중괄호_포함_테스트() {
        formatter.printResult(50);

        String output = outputStream.toString();
        assertThat(output).startsWith("{");
        assertThat(output.trim()).endsWith("}");
    }

    @Test
    @DisplayName("JSON 키는 큰따옴표로 감싸진다")
    void JSON_키_따옴표_테스트() {
        formatter.printResult(20);

        String output = outputStream.toString();
        assertThat(output).contains("\"결과\":");
    }

    @Test
    @DisplayName("JSON 값과 키 사이에 콜론이 있다")
    void JSON_콜론_구분_테스트() {
        formatter.printResult(30);

        String output = outputStream.toString();
        assertThat(output).contains("\"결과\":");
        assertThat(output).contains("30");
    }
}
