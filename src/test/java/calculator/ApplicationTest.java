package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

class ApplicationTest extends NsTest {
    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 다수의_커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\//+\\n//*\\n// \\n11*22+33,44 55");
            assertThat(output()).contains("결과 : 165");
        });
    }

    @Test
    void 공백_입력() {
        assertSimpleTest(() -> {
            run("");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 소수_사용() {
        assertSimpleTest(() -> {
            run("1.0,2.12345,0.8");
            assertThat(output()).contains("결과 : 3.92345");
        });
    }

    @Test
    void 매우_큰_수의_덧셈() {
        assertSimpleTest(() -> {
            String s1 = "";
            String s2 = "";
            String result = "";

            for (int i = 1; i <= 100; i++) {
                s1 = s1.concat(String.valueOf(1));
                s2 = s2.concat(String.valueOf(2));
                result = result.concat(String.valueOf(3));
            }
            run(s1 + "," + s2);
            assertThat(output()).contains("결과 : " + result);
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
    void 예외_테스트_온점_커스텀_구분자() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//.\\n-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_숫자_커스텀_구분자() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//1\\n-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자로_끝나지_않는_식() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,3,"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 연속으로_구분자가_나올_때() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
