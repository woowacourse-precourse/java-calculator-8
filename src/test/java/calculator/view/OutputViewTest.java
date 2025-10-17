package calculator.view;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class OutputViewTest extends NsTest {

    @Test
    void 결과가_정상적으로_출력된다() {
        assertSimpleTest(() -> {
            OutputView outputView = new OutputView();
            outputView.printResult(15);
            assertThat(output()).contains("결과 : 15");
        });
    }

    @Override
    public void runMain() {
    }
}
