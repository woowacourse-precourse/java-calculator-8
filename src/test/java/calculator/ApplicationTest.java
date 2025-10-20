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
    void 음수_포함() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("-1,2,3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_2개_이상의_문자열_사용() {
        assertSimpleTest(() -> {
            run("//##\\n1##2,3");
            assertThat(output().contains("결과 : 6"));
        });
    }

    @Test
    void 정의되지_않은_구분자_사용() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1,2#3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 정의되지_않은_커스텀_구분자_사용() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//#\\n1%2#3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 두자리_이상_숫자_포함() {
        assertSimpleTest(() -> {
            run("1,20,300");
            assertThat(output().contains("결과 : 321"));
        });
    }

    @Test
    void 공백_포함() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("1, 2, 3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 공백_커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("// \\n1 2 3");
            assertThat(output().contains("결과 : 6"));
        });
    }

    @Test
    void 줄바꿈_커스텀_구분자_사용() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//\\n\\n1\\n2\\n3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 이중_슬래시_커스텀_구분자_사용() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("////\\n1//2//3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자_커스텀_구분자_사용() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//6\\n16263"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자_포함_커스텀_구분자_사용() {
        assertSimpleTest(() ->
            assertThatThrownBy(() -> runException("//6!\\n16!26!3"))
                .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 빈_입력() {
        assertSimpleTest(() -> {
            run(" ");
            assertThat(output().contains("결과 : 0"));
        });
    }

    @Test
    void 단일_숫자_입력() {
        assertSimpleTest(() -> {
            run("1");
            assertThat(output().contains("결과 : 1"));
        });
    }

    @Test
    void 음수기호_커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//-\\n1-2-3");
            assertThat(output().contains("결과 : 6"));
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
