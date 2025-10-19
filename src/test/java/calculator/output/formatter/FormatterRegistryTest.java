package calculator.output.formatter;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.input.metadata.InputMetadata;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class FormatterRegistryTest {

    private FormatterRegistry registry;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setup() {
        registry = new FormatterRegistry();
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("기본 포맷으로 결과를 출력한다")
    void 기본_포맷_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "default");

        registry.format(metadata, 10);

        assertThat(outputStream.toString()).contains("결과 : 10");
    }

    @Test
    @DisplayName("JSON 포맷으로 결과를 출력한다")
    void JSON_포맷_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "json");

        registry.format(metadata, 20);

        assertThat(outputStream.toString()).contains("\"결과\"");
        assertThat(outputStream.toString()).contains("20");
    }

    @Test
    @DisplayName("지원하지 않는 포맷은 기본 포맷으로 fallback한다")
    void 지원하지_않는_포맷_fallback_테스트() {
        InputMetadata metadata = new InputMetadata("+", "unknown");

        registry.format(metadata, 30);

        assertThat(outputStream.toString()).contains("결과 : 30");
    }

    @Test
    @DisplayName("빈 문자열 포맷은 기본 포맷을 사용한다")
    void 빈_문자열_포맷_테스트() {
        InputMetadata metadata = new InputMetadata("+", "");

        registry.format(metadata, 40);

        assertThat(outputStream.toString()).contains("결과 : 40");
    }

    @Test
    @DisplayName("대소문자 구분 없이 JSON 포맷을 인식한다")
    void 대소문자_무관_JSON_인식_테스트() {
        InputMetadata metadata1 = new InputMetadata("+", "JSON");
        InputMetadata metadata2 = new InputMetadata("+", "Json");
        InputMetadata metadata3 = new InputMetadata("+", "json");

        registry.format(metadata1, 50);
        String output1 = outputStream.toString();
        outputStream.reset();

        registry.format(metadata2, 60);
        String output2 = outputStream.toString();
        outputStream.reset();

        registry.format(metadata3, 70);
        String output3 = outputStream.toString();

        assertThat(output1).contains("\"결과\"");
        assertThat(output2).contains("\"결과\"");
        assertThat(output3).contains("\"결과\"");
    }

    @Test
    @DisplayName("0을 올바르게 포맷팅한다")
    void 영_포맷팅_테스트() {
        InputMetadata metadata = new InputMetadata("+", "default");

        registry.format(metadata, 0);

        assertThat(outputStream.toString()).contains("결과 : 0");
    }

    @Test
    @DisplayName("음수도 포맷팅할 수 있다")
    void 음수_포맷팅_테스트() {
        InputMetadata metadata = new InputMetadata("-", "default");

        registry.format(metadata, -5);

        assertThat(outputStream.toString()).contains("결과 : -5");
    }

    @Test
    @DisplayName("큰 숫자를 포맷팅한다")
    void 큰_숫자_포맷팅_테스트() {
        InputMetadata metadata = new InputMetadata("*", "default");

        registry.format(metadata, 999999);

        assertThat(outputStream.toString()).contains("결과 : 999999");
    }

    @Test
    @DisplayName("연산자 정보는 포맷팅에 영향을 주지 않는다")
    void 연산자_무관_포맷팅_테스트() {
        InputMetadata metadata1 = new InputMetadata("+", "default");
        InputMetadata metadata2 = new InputMetadata("*", "default");

        registry.format(metadata1, 100);
        String output1 = outputStream.toString();
        outputStream.reset();

        registry.format(metadata2, 100);
        String output2 = outputStream.toString();

        assertThat(output1).isEqualTo(output2);
    }

    @Test
    @DisplayName("FormatterRegistry는 여러 번 사용할 수 있다")
    void 재사용_가능_테스트() {
        InputMetadata metadata = new InputMetadata("+", "default");

        registry.format(metadata, 1);
        registry.format(metadata, 2);
        registry.format(metadata, 3);

        String output = outputStream.toString();
        assertThat(output).contains("결과 : 1");
        assertThat(output).contains("결과 : 2");
        assertThat(output).contains("결과 : 3");
    }
}
