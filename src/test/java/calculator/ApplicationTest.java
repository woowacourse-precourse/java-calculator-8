package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 커스텀_구분자_사용2() {
        assertSimpleTest(() -> {
            run("// \\n1 2 3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 입력받을_때_한글_또는_영어를_입력했을_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,아,d"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 소수와_같은_정수인_값을_입력하지_않은_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,3.5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 공백이_숫자에_포함된_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2, 3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자로_구분하지_않았을_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_형식이_잘못_되었을_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("/;\\n1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Test
    void 커스텀_구분자를_빈값으로_했을_경우 () {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n1,23"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
