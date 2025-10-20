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

        assertSimpleTest(() -> {
            run("//\\\\n1\\2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 연속된_구분자와_앞뒤_구분자_허용() {
        assertSimpleTest(() -> {
            run("1,,2:3:");
            assertThat(output()).contains("결과 : 6");
        });

        assertSimpleTest(() -> {
            run(",1:2:");
            assertThat(output()).contains("결과 : 3");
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
    void 예외_테스트_구분자_1개_입력() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//-\\n1\\2,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자가_아닌_문자_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1,2,a"))
                .isInstanceOf(IllegalArgumentException.class)
                .hasMessageContaining("숫자")
        );
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1,2.5,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("abc"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자에_없는_구분자_사용_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//;\\n1-2,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자에_없는_구분자_사용_예외_2() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1;2,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
