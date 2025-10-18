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
    void 커스텀_구분자_2개이상문자_사용() {
        assertSimpleTest(() -> {
            run("//!!\\n1!!2!!3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 기본_구분자_사용() {
        assertSimpleTest(() -> {
            run("1,2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 구분자_혼합_사용() {
        assertSimpleTest(() -> {
            run("//!\\n1!2,3:4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    void 사용자가_아무것도_입력하지_않은_경우() {
        assertSimpleTest(() -> {
            run("\n");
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
    void 사용자가_공백만_입력한_경우() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(" "))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_잘못된_양식1() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//!1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_잘못된_양식2() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("/!\\n1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 유효하지_않은_커스텀_구분자_사용() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//1\\n1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 유효하지_않은_커스텀_구분자_사용2() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("// \\n1 2 3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 유효하지_않은_커스텀_구분자_사용3() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n1 2 3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
