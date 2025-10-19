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
            run("//;\\n");
            assertThat(output()).contains("결과 : 0");

            run("//;\\n,:;");
            assertThat(output()).contains("결과 : 0");

            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");

            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");

            run("//;\\n10,20;30");
            assertThat(output()).contains("결과 : 60");

            run("// \\n10 20 30");
            assertThat(output()).contains("결과 : 60");
        });
    }

    @Test
    void 커스텀_구분자_미사용() {
        assertSimpleTest(() -> {
            run("\n");
            assertThat(output()).contains("결과 : 0");

            run(",,,");
            assertThat(output()).contains("결과 : 0");

            run(",,1,,2,,3");
            assertThat(output()).contains("결과 : 6");

            run(",,10,,20,,30");
            assertThat(output()).contains("결과 : 60");

            run("99999999999999,1");
            assertThat(output()).contains("결과 : 100000000000000");
        });
    }

    @Test
    void 예외_테스트() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("-1,2,3"))
                    .isInstanceOf(IllegalArgumentException.class);

            assertThatThrownBy(() -> runException("1.2.3"))
                    .isInstanceOf(IllegalArgumentException.class);

            assertThatThrownBy(() -> runException("//0\\n10 20 30"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
