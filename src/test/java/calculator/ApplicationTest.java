package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    @Test
    void 빈_문자열은_0_반환() {
        assertSimpleTest(() -> {
            run("");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1");
            assertThat(output()).contains("결과 : 1");
        });
    }

    @Test
    void 기본_구분자_쉼표_콜론_합산() {
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀과_기본_구분자_혼용() {
        assertSimpleTest(() -> {
            run("//;\\n1;2,3:4");
            assertThat(output()).contains("결과 : 10");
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
    void 연속_구분자_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1,,2"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 말미_구분자_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1,2,"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 비숫자_토큰_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("a,1"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 잘못된_커스텀_헤더_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//\\n1;2"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 다중문자_커스텀_구분자_예외() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//;;\\n1;2"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
