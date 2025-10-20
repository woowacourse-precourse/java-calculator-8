package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;

class ApplicationTest extends NsTest {

    @Test
    void 빈_문자열() {
        assertSimpleTest(() -> {
            run("");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 기본_구분자() {
        assertSimpleTest(() -> {
            run("1,2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    void 콜론_구분자() {
        assertSimpleTest(() -> {
            run("1:2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 혼합_구분자() {
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 다문자_커스텀_구분자() {
        assertSimpleTest(() -> {
            run("//***\\n2***3***4");
            assertThat(output()).contains("결과 : 9");
        });
    }

    @Test
    void 커스텀_구분자_혼합() {
        assertSimpleTest(() -> {
            run("//#\\n1,2:3#4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    void 연속_구분자() {
        assertSimpleTest(() -> {
            run("1,,3");
            assertThat(output()).contains("결과 : 4");
        });
    }

    @Test
    void 구분자_사이_공백() {
        assertSimpleTest(() -> {
            run("1, 2, 3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 제로_포함() {
        assertSimpleTest(() -> {
            run("1,0,3");
            assertThat(output()).contains("결과 : 4");
        });
    }

    @Test
    void 큰_숫자() {
        assertSimpleTest(() -> {
            run("100,200,300");
            assertThat(output()).contains("결과 : 600");
        });
    }

    @Test
    void 음수_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 비숫자_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1,a:3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 잘못된_커스텀_구분자_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//;\\r1;2;3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}