package calculator.output.formatter;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class PlainTextFormatterTest {

    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;
    private PlainTextFormatter formatter;

    @BeforeEach
    void setup() {
        formatter = new PlainTextFormatter();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("default 포맷을 지원한다")
    void default_포맷_지원_테스트() {
        boolean supports = formatter.supports("default");

        assertThat(supports).isTrue();
    }

    @Test
    @DisplayName("대소문자 구분 없이 default를 지원한다")
    void 대소문자_무관_default_지원_테스트() {
        assertThat(formatter.supports("DEFAULT")).isTrue();
        assertThat(formatter.supports("Default")).isTrue();
        assertThat(formatter.supports("default")).isTrue();
    }

    @Test
    @DisplayName("빈 문자열을 지원한다")
    void 빈_문자열_지원_테스트() {
        boolean supports = formatter.supports("");

        assertThat(supports).isTrue();
    }

    @Test
    @DisplayName("공백만 있는 문자열을 지원한다")
    void 공백_문자열_지원_테스트() {
        assertThat(formatter.supports("   ")).isTrue();
        assertThat(formatter.supports("\t")).isTrue();
        assertThat(formatter.supports("\n")).isTrue();
    }

    @Test
    @DisplayName("json 포맷은 지원하지 않는다")
    void json_포맷_미지원_테스트() {
        boolean supports = formatter.supports("json");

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
    @DisplayName("양수를 올바른 형식으로 출력한다")
    void 양수_출력_테스트() {
        formatter.printResult(10);

        assertThat(outputStream.toString()).contains("결과 : 10");
    }

    @Test
    @DisplayName("0을 올바른 형식으로 출력한다")
    void 영_출력_테스트() {
        formatter.printResult(0);

        assertThat(outputStream.toString()).contains("결과 : 0");
    }

    @Test
    @DisplayName("음수를 올바른 형식으로 출력한다")
    void 음수_출력_테스트() {
        formatter.printResult(-5);

        assertThat(outputStream.toString()).contains("결과 : -5");
    }

    @Test
    @DisplayName("큰 숫자를 올바른 형식으로 출력한다")
    void 큰_숫자_출력_테스트() {
        formatter.printResult(999999);

        assertThat(outputStream.toString()).contains("결과 : 999999");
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
        assertThat(output).contains("결과 : 1");
        assertThat(output).contains("결과 : 2");
        assertThat(output).contains("결과 : 3");
    }

    @Test
    @DisplayName("출력 형식이 정확히 일치한다")
    void 출력_형식_정확성_테스트() {
        formatter.printResult(100);

        String output = outputStream.toString().trim();
        assertThat(output).isEqualTo("결과 : 100");
    }

    @Test
    @DisplayName("공백이 포함된 경우에도 지원한다")
    void equalsIgnoreCase_공백_테스트() {
        assertThat(formatter.supports("  default  ")).isTrue();
    }
}
