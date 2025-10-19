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
    void
    다양한_커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//!@#$%^&*\\n1!2@3#4$5%6^7&8*9");
            assertThat(output()).contains("결과 : 45");
        });
    }

    @Test
    void 커스텀_구분자_지정하지_않은_사용자_입력() {
        assertSimpleTest(() -> {
            run("1,2,3,4,5");
            assertThat(output()).contains("결과 : 15");
        });
    }

    @Test
    void 구분자만_연속적으로_나타나는_사용자_입력() {
        assertSimpleTest(() -> {
            run(",,,,,,,,");
            assertThat(output()).contains("결과 : 0");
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
    void 커스텀_지정_형식이_올바르지_않은_사용자_입력_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//@#\\t1@3#4"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 지정되지_않은_구분자_사용_사용자_입력_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//:\\n1!2@3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 지정되지_않은_구분자만_연속해_나타나는_사용자_입력_예외_발생() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("------------"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자를_커스텀_구분자로_사용한_사용자_입력_예외_발생() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("//123\\n4152637"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("구분자에는 숫자가 들어갈수 없습니다.");
        });
    }

    @Test
    void 숫자_0이_단독으로_입력된_경우_예외_발생() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("0"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("양수만 입력 하세요.");
        });
    }

    @Test
    void 숫자_0으로만_이루어진_문자열이_입력된_경우_예외_발생() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("0000,000,000"))
                    .isInstanceOf(IllegalArgumentException.class)
                    .hasMessage("양수만 입력 하세요.");
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
