package calculator.controller;

import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.domain.Calculator;
import calculator.domain.impl.StringCalculator;
import calculator.view.IOHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class CalculatorControllerTest {

    @Test
    @DisplayName("기본 구분자(쉼표)를 사용한 덧셈 기능 테스트")
    void calculateWithDefaultDelimiter() {
        // given
        String input = "1,2,3";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when
        controller.run();

        // then
        assertThat(mockIOHandler.getPrintedResult()).isEqualTo(6);
    }

    @Test
    @DisplayName("입력값이 null일 경우 0을 반환한다")
    void nullInput() {
        // given
        String input = null;
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when
        controller.run();

        // then
        assertThat(mockIOHandler.getPrintedResult()).isEqualTo(0);
    }

    @Test
    @DisplayName("입력값이 빈 문자열일 경우 0을 반환한다")
    void emptyInput() {
        // given
        String input = "";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when
        controller.run();

        // then
        assertThat(mockIOHandler.getPrintedResult()).isEqualTo(0);
    }

    @Test
    @DisplayName("쉼표와 콜론을 모두 구분자로 사용 가능")
    void supportColonDelimiter() {
        // given
        String input = "1,2:3";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when
        controller.run();

        // then
        assertThat(mockIOHandler.getPrintedResult()).isEqualTo(6);
    }

    @Test
    @DisplayName("커스텀 구분자를 사용하여 덧셈을 수행한다")
    void customDelimiter() {
        // given
        String input = "//;\\n1;2;3";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when
        controller.run();

        // then
        assertThat(mockIOHandler.getPrintedResult()).isEqualTo(6);
    }

    @Test
    @DisplayName("입력값에 음수가 포함되어 있을 경우 예외를 발생시킨다")
    void throwExceptionOnNegativeNumber() {
        // given
        String input = "1,-2,3";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when & then
        assertThatThrownBy(() -> controller.run())
                .isExactlyInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("기본 구분자 외의 문자가 포함된 경우 예외를 발생시킨다")
    void throwExceptionOnInvalidCharacter() {
        // given
        String input = "1;2;3";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when & then
        assertThatThrownBy(() -> controller.run())
                .isExactlyInstanceOf(IllegalArgumentException.class);
    }

    @Test
    @DisplayName("커스텀 구분자와 기본 구분자를 함께 사용한다")
    void useCustomAndDefaultDelimiters() {
        // given
        String input = "//;\\n3;1,2";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when
        controller.run();

        // then
        assertThat(mockIOHandler.getPrintedResult()).isEqualTo(6);
    }

    @Test
    @DisplayName("숫자가 아닌 문자가 포함된 경우 IllegalArgumentException을 발생시킨다")
    void throwExceptionOnNonNumericCharacter() {
        // given
        String input = "1,a,2";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        Calculator calculator = new StringCalculator();
        CalculatorController controller = new CalculatorController(mockIOHandler, calculator);

        // when & then
        assertThatThrownBy(() -> controller.run())
                .isExactlyInstanceOf(IllegalArgumentException.class);
    }

    // 테스트를 위한 가짜 IOHandler 구현체
    private static class MockIOHandler implements IOHandler {
        private final String input;
        private Integer printedResult;

        public MockIOHandler(String input) {
            this.input = input;
        }

        @Override
        public String readInput() {
            return input;
        }

        @Override
        public void printResult(int result) {
            this.printedResult = result;
        }

        public Integer getPrintedResult() {
            return printedResult;
        }
    }
}