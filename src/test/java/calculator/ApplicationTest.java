package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.assertj.core.api.Assertions;
import org.junit.jupiter.api.Test;

class ApplicationTest extends NsTest {
    @Test
    void feature1_success() {
        assertSimpleTest(
                () -> {
                    run("1,2,3");
                    Assertions.assertThat(output().contains("1,2,3")).isTrue();
                }
        );
    }

    @Test
    void feature2_success() {

        String input = "//;\\n1;2;3";

        assertSimpleTest(
                () -> {
                    run(input);
                    String customeDelimeter = output().split("\n")[2];
                    assertThat(customeDelimeter).isEqualTo(";");
                }
        );
    }


    @Test
    void feature2_fali_case1() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("///;\\n1;2;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void feature2_fali_case2() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\\n1;2;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void feature2_fali_case3() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("/15613/;\\\n1;2;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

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

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
