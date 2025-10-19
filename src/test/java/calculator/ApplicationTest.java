package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.service.CalculatorService;
import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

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
    void 쉼표_구분자_테스트() {
        assertSimpleTest(() -> {
            run("1,2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 콜론_구분자_테스트() {
        assertSimpleTest(() -> {
            run("1:2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 쉼표_콜론_혼합_테스트() {
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자와_기본_구분자_혼합() {
        assertSimpleTest(() -> {
            run("//;\\n1,2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 잘못된_커스텀_구분자_형식_테스트1() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 잘못된_커스텀_구분자_형식_테스트2() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\'1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 빈_문자열_테스트() {
        CalculatorService service = new CalculatorService();
        assertThat(service.calculate("")).isEqualTo(0);
    }


    @Test
    void 한자릿수_이상_숫자_테스트() {
        assertSimpleTest(() -> {
            run("100,200,300");
            assertThat(output()).contains("결과 : 600");
        });
    }

    @Test
    void 커스텀_구분자_여러_글자() {
        assertSimpleTest(() -> {
            run("//***\\n1***2***3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자_숫자() {
        assertSimpleTest(() -> {
            run("//1\\n21212");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자_특수문자() {
        assertSimpleTest(() -> {
            run("//@\\n1@2@3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자_없이_슬래시만() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n123"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 공백_커스텀_구분자() {
        assertSimpleTest(() -> {
            run("// \\n1 2 3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 백슬래시n_없이_슬래시만() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 슬래시_하나만() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("/;\\n1;2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 음수_여러개() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,-2,-3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자가_아닌_문자() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,a,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 공백_포함() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1, 2, 3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
