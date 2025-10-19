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
    void 공백_테스트(){
        assertSimpleTest(() -> {
            run("\n");
            assertThat(output().contains("결과 : 0")).isTrue();
        });
    }

    @Test
    void 공백_테스트2(){
        assertSimpleTest(() ->{
            run(" ");
            assertThat(output().contains("결과 : 0")).isTrue();
        });
    }

    @Test
    void 공백_사이_입력() {
        assertSimpleTest(() -> {
            run("   1   :   2  :    3");
            assertThat(output().contains("결과 : 6")).isTrue();
        });
    }

    @Test
    void 커스텀구분자_공백() {
        assertSimpleTest(() -> {
            run("// \\n1 2 3");
            assertThat(output().contains("결과 : 6")).isTrue();
        });
    }

    @Test
    void 커스텀구분자_숫자() {
        assertSimpleTest(() -> {
            run("//0\\n10203");
            assertThat(output().contains("결과 : 6")).isTrue();
        });
    }

    @Test
    void 커스텀구분자_예약어() {
        assertSimpleTest(() -> {
            run("//+\\n1+2+3");
            assertThat(output().contains("결과 : 6")).isTrue();
        });
    }

    @Test
    void 커스텀구분자_두글자() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//__\\n1__2__3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
