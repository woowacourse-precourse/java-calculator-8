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
    void 다양한_커스텀_구분자_사용_성공() {
        String[] testCases = {
                "///\\n1/2:3,4",
                "//\\\\n1,2:3\\4",
                "//^\\n1,2:3^4",
                "//[\\n1,2:3[4",
                "//]\\n1,2:3]4",
                "//|\\n1,2:3|4",
                "//-\\n1,2:3-4"
        };

        for (int i=0; i<testCases.length; i++) {
            String testCase = testCases[i];
            int num = i+1;
            assertSimpleTest(() -> {
                System.out.println("테스트 케이스 " + num  + " = " + testCase);
                run(testCase);
                assertThat(output()).contains("결과 : 10");
            });
        }
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
