package calculator.controller;

import calculator.view.IOHandler;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

class CalculatorControllerTest {

    @Test
    @DisplayName("기본 구분자(쉼표)를 사용한 덧셈 기능 테스트")
    void calculateWithDefaultDelimiter() {
        // given
        String input = "1,2,3";
        MockIOHandler mockIOHandler = new MockIOHandler(input);
        CalculatorController controller = new CalculatorController(mockIOHandler);

        // when
        controller.run();

        // then
        // 현재 계산 로직이 없어서 0이 나오므로, 이 테스트는 실패해야 정상입니다.
        // 최종적으로 6이 출력되는지 확인해야 합니다.
        assertThat(mockIOHandler.getPrintedResult()).isEqualTo(6);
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