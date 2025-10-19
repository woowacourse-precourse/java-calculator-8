package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

class MyCalculatorTest extends NsTest {

    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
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
    void 숫자_공백_테스트() {
        assertSimpleTest(() -> {
            run("//;\\n1; 2; 3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 빈값_입력() {
        assertSimpleTest(() -> {
            run("\n"); //아무것도 없이 Enter만 입력
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 연속된_구분자_테스트() {
        assertSimpleTest(() -> {
            run("//;\\n1;;;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 소수_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1.1,2.2,3.3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
