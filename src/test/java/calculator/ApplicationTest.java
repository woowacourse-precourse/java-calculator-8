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
    void 커스텀_기본_구분자_혼합() {
        assertSimpleTest(() -> {
            run("//!\\n3!4!5,6!7");
            assertThat(output()).contains("결과 : 25");
        });
    }

    @Test
    void 커스텀_다문자_구분자() {
        assertSimpleTest(() -> {
            run("//;;;\\n3;;;4;;;5");
            assertThat(output()).contains("결과 : 12");
        });
    }

    @Test
    void 커스텀_공백_구분자() {
        assertSimpleTest(() -> {
            run("// \\n1 2 3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 빈토큰_중간_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 빈토큰_마지막_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 공백_포함_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1, 2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자아님_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,a,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 플러스기호_숫자내부금지_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,+4"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 마이너스기호_숫자내부금지_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // 정수오버플로우 범위도 정상 작동하도록 리팩토링할지 고민중(long)
    @Test
    void 정수오버플로우_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("2147483648"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀구분자_비어있음_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
