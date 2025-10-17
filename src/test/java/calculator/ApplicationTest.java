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
    void 커스텀_구분자_복수() {
        assertSimpleTest(() -> {
            run("//[]{}|\\n1[7}9|10");
            assertThat(output()).contains("결과 : 27");
        });
    }
    @Test
    void 커스텀_구분자_특수문자1() {
        assertSimpleTest(() -> {
            run("//`\\n1`2`3");
            assertThat(output().contains("결과 : 6"));
        });
    }

    @Test
    void 커스텀_구분자_특수문자2() {
        assertSimpleTest(() -> {
            run("//~\\n1~2~3");
            assertThat(output().contains("결과 : 6"));
        });
    }

    @Test
    void 모든_커스텀_구분자() {
        assertSimpleTest(() -> {
            run("//!@#$%^&*;,`~()_+-=\\|\\n1!2@3#4$5%6^7&8*9;10,11`12~13(14)15");
            assertThat(output().contains("결과 : 120"));
        });
    }


    @Test
    void 기본입력() {
        assertSimpleTest(() -> {
            run("1,2,3");
            assertThat(output().contains("결과 : 6"));
        });
    }

    @Test
    void 음수_실패() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자아닌값_실패() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("//;\\n1,2,abc"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 공백_포함_실패() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("//;\\n1, 2, 3"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }
    @Test
    void 미포함_구분자_실패() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("//;\\n1;2;3,|"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void 커스텀_구분자_알파벳_실패() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//AB\\n1A2B3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_오버플로우() {
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("//[]{}\\n1[7}99999999999999999999999"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
