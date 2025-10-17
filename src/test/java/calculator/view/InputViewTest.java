package calculator.view;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class InputViewTest extends NsTest {

    private String readValue;

    @BeforeEach
    void setUp() {
        readValue = null;
    }

    @Test
    void 한줄_입력은_그대로_반환() {
        assertSimpleTest(() -> {
            run("1,2");
            assertThat(readValue).isEqualTo("1,2");
        });
    }

    @Test
    void 커스텀_구분자는_두번째_줄과_결합() {
        assertSimpleTest(() -> {
            run("//;\n1;2;3");
            assertThat(readValue).isEqualTo("//;\n1;2;3");
        });
    }

    @Test
    void 입력이_null이면_빈문자열() {
        assertSimpleTest(() -> {
            run();
            assertThat(readValue).isEmpty();
        });
    }

    @Override
    public void runMain() {
        InputView inputView = new InputView();
        readValue = inputView.readInput();
    }
}
