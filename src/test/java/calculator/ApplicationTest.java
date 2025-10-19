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
    void 커스텀_구분자_사용2() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자_기본_구분자_복합_사용() {
        assertSimpleTest(() -> {
            run("//;\\n1;2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자가_메타문자여도_정상적으로_동작() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }


    @Test
    void 커스텀_구분자가_여러문자여도_정상적으로_동작() {
        assertSimpleTest(() -> {
            run("//***\\n1***2***3");
            assertThat(output()).contains("결과 : 6");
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
    void 빈_문자열_입력_0_반환() {
        assertSimpleTest(() -> {
            run("\n");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 커스텀_헤더_미종료_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("커스텀 헤더가 시작됐지만 종료 토큰을 찾지 못했습니다.")
        );
    }

    @Test
    void 숫자_아닌값_포함_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,a,3"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("숫자가 아닌 값이 포함되어 있습니다")
        );
    }

    @Test
    void 커스텀_구분자만_정의된_입력은_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("구분자만 입력되었습니다. 숫자 본문이 없습니다.")
        );
    }


    @Test
    void 커스텀_구분자로_백슬러시_입력() {
        assertSimpleTest(() -> {
            run("//\\\\n1\\2\\3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자로_개행문자_입력() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n\\n1\\n2\\n3"))
                        .isInstanceOf(IllegalArgumentException.class)
                        .hasMessage("\\n은 구분자로 사용할 수 없습니다.")
        );
    }



    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
