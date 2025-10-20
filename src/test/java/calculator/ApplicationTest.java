package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    @Test
    void 커스텀_구분자_사용1() {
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

    @Test
    void 기본_구분자_혼합사용1() {
        assertSimpleTest(() -> {
            run("//;\\n1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 기본_구분자_혼합사용2() {
        assertSimpleTest(() -> {
            run("//;\\n1:2:3,4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    void 커스텀_구분자_사용2() {
        assertSimpleTest(() -> {
            run("//a\\n1a2a3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자_사용3() {
        assertSimpleTest(() -> {
            run("//<\\n1<2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    void 커스텀과_기본_구분자_혼합사용1() {
        assertSimpleTest(() -> {
            run("//;\\n1:2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀과_기본_구분자_혼합사용2() {
        assertSimpleTest(() -> {
            run("//a\\n1a2,3,4a5;6");
            assertThat(output()).contains("결과 : 21");
        });
    }

    @Test
    void 공백_문자열_테스트() {
        assertSimpleTest(() -> {
            run("  ");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 단일_숫자_테스트() {
        assertSimpleTest(() -> {
            run("123");
            assertThat(output()).contains("결과 : 123");
        });
    }

    @Test
    void 공백이_존재하는_숫자_테스트1() {
        assertSimpleTest(() -> {
            run("1  23");
            assertThat(output()).contains("결과 : 123");
        });
    }

    @Test
    void 공백이_존재하는_숫자_테스트2() {
        assertSimpleTest(() -> {
            run("//a\\n1  23a5");
            assertThat(output()).contains("결과 : 128");
        });
    }

    //----------------------예외 테스트----------------------

    @Test
    void 두글자_이상_커스텀_구분자_예외_테스트1() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//aa\\n3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 두글자_이상_커스텀_구분자_예외_테스트2() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//aa\\n3aa4,5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 마이너스_커스텀_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//-\\n3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 공백_커스텀_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 음수값_예외_테스트1() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,1"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 음수값_예외_테스트2() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,1:3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 음수값_예외_테스트3() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//a\\n-3a4a5"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자에_문자가_석여있는_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1a,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 잘못된_구분자_사용_예외_테스트1() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 잘못된_구분자_사용_예외_테스트2() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,,"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 잘못된_구분자_사용_예외_테스트3() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,:2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 잘못된_구분자_사용_예외_테스트4() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//a\\na3a4"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 잘못된_구분자_사용_예외_테스트5() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//a\\n3a4,"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
}
