package calculator.app;

import calculator.model.StringAddCalculator;
import calculator.model.StringParser;
import calculator.support.InputStub;
import calculator.support.OutputSpy;
import calculator.view.KoreanMessageFormatter;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CalculatorControllerTest {

    @Test
    void run_호출시_프롬프트_1회_먼저_출력() {
        var input = new InputStub("1,2:3");
        var output = new OutputSpy();
        var controller = new CalculatorController(
                input, output,
                new StringParser(), new StringAddCalculator(),
                new KoreanMessageFormatter()
        );

        controller.run();

        assertThat(output.lines().get(0)).isEqualTo("덧셈할 문자열을 입력해 주세요.");
        assertThat(output.count("덧셈할 문자열을 입력해 주세요.")).isEqualTo(1);
    }

    @Test
    void valid_input_prints_result_line() {
        var input = new InputStub("1,2:3");
        var output = new OutputSpy();
        var controller = new CalculatorController(
                input, output,
                new StringParser(), new StringAddCalculator(),
                new KoreanMessageFormatter()
        );

        controller.run();

        assertThat(output.lastLine()).isEqualTo("결과 : 6");
    }
}