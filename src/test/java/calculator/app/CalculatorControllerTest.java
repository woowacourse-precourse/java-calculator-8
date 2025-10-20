package calculator.app;

import calculator.model.StringAddCalculator;
import calculator.model.StringParser;
import calculator.support.InputStub;
import calculator.support.OutputSpy;
import calculator.view.KoreanMessageFormatter;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.*;

class CalculatorControllerTest {

    @Test
    void run_호출시_프롬프트_1회_먼저_출력() {
        var input = new InputStub("1,2:3");
        var output = new OutputSpy();
        var controller = new CalculatorController(
                input, output, new StringParser(), new StringAddCalculator(), new KoreanMessageFormatter()
        );

        controller.run();

        assertThat(output.lines()).hasSize(2);
        assertThat(output.lines().get(0)).isEqualTo("덧셈할 문자열을 입력해 주세요.");
        assertThat(output.lines().get(1)).isEqualTo("결과 : 6");
        assertThat(output.count("덧셈할 문자열을 입력해 주세요.")).isEqualTo(1);
    }

    @Test
    void valid_input_prints_result_line() {
        var input = new InputStub("1,2:3");
        var output = new OutputSpy();
        var controller = new CalculatorController(
                input, output, new StringParser(), new StringAddCalculator(), new KoreanMessageFormatter()
        );

        controller.run();

        assertThat(output.lastLine()).isEqualTo("결과 : 6");
    }

    @Test
    void custom_two_line_input_is_assembled_and_printed() {
        var input = new InputStub("//;", "1;2;3");
        var output = new OutputSpy();
        var controller = new CalculatorController(
                input, output, new StringParser(), new StringAddCalculator(), new KoreanMessageFormatter()
        );

        controller.run();

        assertThat(output.lines()).containsExactly(
                "덧셈할 문자열을 입력해 주세요.",
                "결과 : 6"
        );
    }

    @Test
    void parser_throws_then_propagate_and_no_result_output() {
        var input = new InputStub("BAD");
        var output = new OutputSpy();
        var controller = new CalculatorController(
                input, output, new StringParser(), new StringAddCalculator(), new KoreanMessageFormatter()
        );

        assertThatThrownBy(controller::run)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageStartingWith("[형식오류]");

        assertThat(output.lines()).containsExactly("덧셈할 문자열을 입력해 주세요.");
    }
}