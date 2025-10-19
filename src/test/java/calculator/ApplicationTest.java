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
    void 커스텀_구분자_사용_계산기() {
        assertSimpleTest(() -> {
            run("//;\\n1;2,3:4,5");
            assertThat(output()).contains("결과 : 15");
        });
    }

    @Test
    void 커스텀_구분자_여러개사용_계산기() {
        assertSimpleTest(() -> {
            run("//;\\n//.\\n1;2,3:4.5");
            assertThat(output()).contains("결과 : 15");
        });
    }


    @Test
    void 커스텀_구분자_사용안함() {
        assertSimpleTest(() -> {
            run("1,2,3:4");
            assertThat(output()).isEqualTo("덧셈할 문자열을 입력해 주세요.\n결과 : 10");
        });
    }


    // 빈 문자열이 입력되면 0을 반환
    @Test
    void 빈값입력_테스트() {
        assertSimpleTest(() -> {
            run("");
            assertThat(output()).contains("결과 : 0");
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
    void 시작문자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("s1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 마지막문자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,3s"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자아님_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2s,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 음수_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,-2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
