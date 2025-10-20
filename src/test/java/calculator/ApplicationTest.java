package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    @Test
    void 기본_구분자_사용_1() {
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 기본_구분자_사용_2() {
        assertSimpleTest(() -> {
            run("1,2,3,4,5");
            assertThat(output()).contains("결과 : 15");
        });
    }

    @Test
    void 기본_구분자_사용_3() {
        assertSimpleTest(() -> {
            run("3:7:11");
            assertThat(output()).contains("결과 : 21");
        });
    }

    @Test
    void 커스텀_구분자_사용_1() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 커스텀_구분자_사용_2() {
        assertSimpleTest(() -> {
            run("//123\\n312351231212323");
            assertThat(output()).contains("결과 : 43");
        });
    }

    @Test
    void 커스텀_구분자_사용_3() {
        assertSimpleTest(() -> {
            run("//\\n");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 커스텀_구분자_사용_4() {
        assertSimpleTest(() -> {
            run("//\\n111");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    void 커스텀_구분자_사용_5() {
        assertSimpleTest(() -> {
            run("//!\\n1:2,3!100");
            assertThat(output()).contains("결과 : 106");
        });
    }

    @Test
    void 커스텀_구분자_사용_6() {
        assertSimpleTest(() -> {
            run("////\\n2//100");
            assertThat(output()).contains("결과 : 102");
        });
    }

    @Test
    void 예외_테스트_1() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n\\n1\\n2\\n3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_2() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("wow\\n1wow2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_3() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//123"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_4() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(" // \\n1 2 3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_5() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_6() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//-\\n-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_7() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n "))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_8() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("// \\n "))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_9() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",:,"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 예외_테스트_10() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("// \\nmy name is"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

//    @Test
//    void 커스텀_구분자_사용() {
//        assertSimpleTest(() -> {
//            run("//;\\n1");
//            assertThat(output()).contains("결과 : 1");
//        });
//    }
//
//    @Test
//    void 예외_테스트() {
//        assertSimpleTest(() ->
//                assertThatThrownBy(() -> runException("-1,2,3"))
//                        .isInstanceOf(IllegalArgumentException.class)
//        );
//    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
