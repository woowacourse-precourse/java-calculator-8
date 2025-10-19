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
    void 예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 빈_문자열_사용() {
        assertSimpleTest(() -> {
            run("");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void null_사용() {
        assertSimpleTest(() -> {
            run();
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 쉼표_사용() {
        assertSimpleTest(() -> {
            run("1,2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    void 콜론_사용() {
        assertSimpleTest(() -> {
            run("1:2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    void 둘다_사용() {
        assertSimpleTest(() -> {
            run("1:2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 모든_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1;2,3:4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    void 소수와_기본구분자_사용() {
        assertSimpleTest(() -> {
            run("1,2,3:4:3.5");
            assertThat(output()).contains("결과 : 13.5");
        });
    }

    @Test
    void 소수와_커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1;2,3:4:3.5");
            assertThat(output()).contains("결과 : 13.5");
        });
    }

    @Test
    void 정의되지_않은_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1[3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 연속된_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자_시그니처_비었을때_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 여러개_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;;\\n1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//3\n1,3,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자_없이_사용된_음수부호_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n1,3;3-2:1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 음수부호_연속사용_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n1,3;3-2:1,--3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 음수부호_단독사용_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\n1,3;3-2:1,--3,-"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자_없이_사용된_소수점_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\n1,3;3-2:1.93.5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 소수점_연속사용_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\n1,3;3-2:1,--3,9..9"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 소수점_단독사용_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\n1,3;3-2:1,--3,-,."))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자가_아닌_문자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,a,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자로_끝나는_문자열_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
