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
    void 소수점_포함_양수_계산() {
        assertSimpleTest(() -> {
            run("1.4,2.1");
            assertThat(output()).contains("결과 : 3.5");
        });
    }

    @Test
    void 소수점_혼합_계산() {
        assertSimpleTest(() -> {
            run("1.5,2:3.34");
            assertThat(output()).contains("결과 : 6.84");
        });
    }

    @Test
    void 커스텀_구분자_소수점() {
        assertSimpleTest(() -> {
            run("//;\\n1.2;2.3;3");
            assertThat(output()).contains("결과 : 6.5");
        });
    }

    @Test
    void 정규식_특수문자_구분자_마침표() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//.\\n1.2.3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
