package calculator.output;

import static org.assertj.core.api.Assertions.assertThat;

import java.io.ByteArrayOutputStream;
import java.io.PrintStream;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class OutputDeviceTest {

    private OutputDevice outputDevice;
    private final ByteArrayOutputStream outputStream = new ByteArrayOutputStream();
    private final PrintStream originalOut = System.out;

    @BeforeEach
    void setup() {
        outputDevice = new OutputDevice();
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
        outputDevice.printResult(10);

        assertThat(outputStream.toString()).contains("결과 : 10");
    }

    @Test
    @DisplayName("0을 결과로 출력할 수 있다")
    void 영_결과_출력_테스트() {
        outputDevice.printResult(0);

        assertThat(outputStream.toString()).contains("결과 : 0");
    }

    @Test
    @DisplayName("음수를 결과로 출력할 수 있다")
    void 음수_결과_출력_테스트() {
        outputDevice.printResult(-5);

        assertThat(outputStream.toString()).contains("결과 : -5");
    }

    @Test
    @DisplayName("큰 숫자를 결과로 출력할 수 있다")
    void 큰_숫자_결과_출력_테스트() {
        outputDevice.printResult(999999);

        assertThat(outputStream.toString()).contains("결과 : 999999");
    }


    @Test
    @DisplayName("안내 메시지와 결과를 연속으로 출력할 수 있다")
    void 안내_메시지와_결과_연속_출력_테스트() {
        outputDevice.printAdditionGuide();
        outputDevice.printResult(15);

        String output = outputStream.toString();
        assertThat(output).contains("덧셈할 문자열을 입력해 주세요.");
        assertThat(output).contains("결과 : 15");
    }

}
