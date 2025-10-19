package calculator.output.device;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.input.metadata.InputMetadata;
import calculator.output.formatter.FormatterRegistry;
import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OutputDeviceTest {

    private FormatterRegistry formatterRegistry;
    private OutputDevice outputDevice;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setup() {
        formatterRegistry = new FormatterRegistry();
        outputDevice = new OutputDevice(formatterRegistry);
        System.setOut(new PrintStream(outputStream));
    }

    @AfterEach
    void tearDown() {
        System.setOut(originalOut);
    }

    @Test
    @DisplayName("안내 메시지를 출력한다")
    void 안내_메시지_출력_테스트() {
        outputDevice.printAdditionGuide();

        assertThat(outputStream.toString()).contains("덧셈할 문자열을 입력해 주세요.");
    }

    @Test
    @DisplayName("안내 메시지 출력 시 줄바꿈이 포함된다")
    void 안내_메시지_줄바꿈_테스트() {
        outputDevice.printAdditionGuide();

        String output = outputStream.toString();
        assertThat(output).endsWith("\n");
    }

    @Test
    @DisplayName("안내 메시지를 여러 번 출력할 수 있다")
    void 안내_메시지_여러번_출력_테스트() {
        outputDevice.printAdditionGuide();
        outputDevice.printAdditionGuide();
        outputDevice.printAdditionGuide();

        String output = outputStream.toString();
        int count = output.split("덧셈할 문자열을 입력해 주세요.").length - 1;
        assertThat(count).isEqualTo(3);
    }

    @Test
    @DisplayName("기본 포맷으로 결과를 출력한다")
    void 기본_포맷_결과_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "default");

        outputDevice.printResult(metadata, 10);

        assertThat(outputStream.toString()).contains("결과 : 10");
    }

    @Test
    @DisplayName("JSON 포맷으로 결과를 출력한다")
    void JSON_포맷_결과_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "json");

        outputDevice.printResult(metadata, 20);

        String output = outputStream.toString();
        assertThat(output).contains("\"결과\"");
        assertThat(output).contains("20");
    }

    @Test
    @DisplayName("다양한 메타데이터로 결과를 출력할 수 있다")
    void 다양한_메타데이터_결과_출력_테스트() {
        InputMetadata metadata1 = new InputMetadata("+", "default");
        InputMetadata metadata2 = new InputMetadata("*", "json");
        InputMetadata metadata3 = new InputMetadata("-", "default");

        outputDevice.printResult(metadata1, 10);
        String output1 = outputStream.toString();
        outputStream.reset();

        outputDevice.printResult(metadata2, 20);
        String output2 = outputStream.toString();
        outputStream.reset();

        outputDevice.printResult(metadata3, 30);
        String output3 = outputStream.toString();

        assertThat(output1).contains("결과 : 10");
        assertThat(output2).contains("\"결과\"");
        assertThat(output2).contains("20");
        assertThat(output3).contains("결과 : 30");
    }

    @Test
    @DisplayName("0을 결과로 출력할 수 있다")
    void 영_결과_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "default");

        outputDevice.printResult(metadata, 0);

        assertThat(outputStream.toString()).contains("결과 : 0");
    }

    @Test
    @DisplayName("음수를 결과로 출력할 수 있다")
    void 음수_결과_출력_테스트() {
        InputMetadata metadata = new InputMetadata("-", "default");

        outputDevice.printResult(metadata, -5);

        assertThat(outputStream.toString()).contains("결과 : -5");
    }

    @Test
    @DisplayName("큰 숫자를 결과로 출력할 수 있다")
    void 큰_숫자_결과_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "default");

        outputDevice.printResult(metadata, 999999);

        assertThat(outputStream.toString()).contains("결과 : 999999");
    }

    @Test
    @DisplayName("OutputDevice는 FormatterRegistry에 의존한다")
    void OutputDevice_의존성_검증() {
        FormatterRegistry registry = new FormatterRegistry();

        OutputDevice device = new OutputDevice(registry);

        assertThat(device).isNotNull();
    }

    @Test
    @DisplayName("안내 메시지와 결과를 연속으로 출력할 수 있다")
    void 안내_메시지와_결과_연속_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "default");

        outputDevice.printAdditionGuide();
        outputDevice.printResult(metadata, 15);

        String output = outputStream.toString();
        assertThat(output).contains("덧셈할 문자열을 입력해 주세요.");
        assertThat(output).contains("결과 : 15");
    }

    @Test
    @DisplayName("여러 포맷으로 순차적으로 결과를 출력할 수 있다")
    void 여러_포맷_순차_출력_테스트() {
        outputDevice.printResult(new InputMetadata("+", "default"), 10);
        outputDevice.printResult(new InputMetadata("*", "json"), 20);
        outputDevice.printResult(new InputMetadata("-", "default"), 30);

        String output = outputStream.toString();
        assertThat(output).contains("결과 : 10");
        assertThat(output).contains("\"결과\"");
        assertThat(output).contains("20");
        assertThat(output).contains("결과 : 30");
    }

    @Test
    @DisplayName("지원하지 않는 포맷은 기본 포맷으로 출력된다")
    void 지원하지_않는_포맷_기본_포맷_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "unsupported");

        outputDevice.printResult(metadata, 99);

        assertThat(outputStream.toString()).contains("결과 : 99");
    }

    @Test
    @DisplayName("빈 문자열 포맷은 기본 포맷으로 출력된다")
    void 빈_문자열_포맷_기본_포맷_출력_테스트() {
        InputMetadata metadata = new InputMetadata("+", "");

        outputDevice.printResult(metadata, 77);

        assertThat(outputStream.toString()).contains("결과 : 77");
    }

    @Test
    @DisplayName("연산자 정보는 포맷팅에 영향을 주지 않는다")
    void 연산자_무관_포맷팅_테스트() {
        InputMetadata metadata1 = new InputMetadata("+", "default");
        InputMetadata metadata2 = new InputMetadata("*", "default");

        outputDevice.printResult(metadata1, 100);
        String output1 = outputStream.toString();
        outputStream.reset();

        outputDevice.printResult(metadata2, 100);
        String output2 = outputStream.toString();

        assertThat(output1).isEqualTo(output2);
    }

    @Test
    @DisplayName("대소문자 구분 없이 JSON 포맷을 인식한다")
    void 대소문자_무관_JSON_인식_테스트() {
        outputDevice.printResult(new InputMetadata("+", "JSON"), 50);
        String output1 = outputStream.toString();
        outputStream.reset();

        outputDevice.printResult(new InputMetadata("+", "Json"), 60);
        String output2 = outputStream.toString();
        outputStream.reset();

        outputDevice.printResult(new InputMetadata("+", "json"), 70);
        String output3 = outputStream.toString();

        // then
        assertThat(output1).contains("\"결과\"");
        assertThat(output2).contains("\"결과\"");
        assertThat(output3).contains("\"결과\"");
    }

    @Test
    @DisplayName("FormatterRegistry를 통해 올바른 Formatter가 선택된다")
    void FormatterRegistry를_통한_포맷_선택_검증() {
        InputMetadata defaultMetadata = new InputMetadata("+", "default");
        InputMetadata jsonMetadata = new InputMetadata("+", "json");

        outputDevice.printResult(defaultMetadata, 42);
        String defaultOutput = outputStream.toString();
        outputStream.reset();

        outputDevice.printResult(jsonMetadata, 42);
        String jsonOutput = outputStream.toString();

        assertThat(defaultOutput).contains("결과 : 42");
        assertThat(jsonOutput).contains("\"결과\"");
        assertThat(defaultOutput).doesNotContain("\"결과\"");
        assertThat(jsonOutput).doesNotContain("결과 :");
    }
}
