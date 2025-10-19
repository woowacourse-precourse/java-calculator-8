package calculator.controller;

import calculator.view.View;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.AssertionsForClassTypes.assertThat;
import static org.assertj.core.api.AssertionsForClassTypes.assertThatThrownBy;

class CalculatorControllerTest {
    static class FakeView extends View {
        private final String input;
        private int printedResult;

        public FakeView(String input) {
            this.input = input;
        }

        @Override
        public String inputNumbers() {
            return input;
        }

        @Override
        public void outputView(int result) {
            this.printedResult = result;
        }

        public int getPrintedResult() {
            return printedResult;
        }
    }

    @Test
    void 입력값을_받고_계산_결과를_출력한다() {
        // given
        FakeView fakeView = new FakeView("1,2,3");
        CalculatorController controller = new CalculatorController(fakeView);

        // when
        controller.execute();

        // then
        assertThat(fakeView.getPrintedResult()).isEqualTo(6);
    }

    @Test
    void 잘못된_입력값이_들어오면_예외가_발생한다() {
        FakeView fakeView = new FakeView("-1,2,3");
        CalculatorController controller = new CalculatorController(fakeView);

        assertThatThrownBy(controller::execute)
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("음수는 허용되지 않습니다.");
    }
}

