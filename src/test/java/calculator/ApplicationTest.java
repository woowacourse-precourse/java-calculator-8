package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.Assertions.assertThat;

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
    void 입력값_검증_올바른_입력값_예외없이_종료() {
        assertSimpleTest(() -> {
            run("1,2:3");
        });
    }

    @Test
    void 입력값_검증_입력이_빈_문자열이면_예외없이_종료() {
        assertSimpleTest(() -> {
            run("");
        });
    }

    @Test
    void 입력값_검증_공백만_있으면_예외없이_종료() {
        assertSimpleTest(() -> run("   "));
    }

    @Test
    void 입력값_검증_토큰_양끝_공백_허용() {
        assertSimpleTest(() -> run(" 1 , 2 : 3 "));
    }

    @Test
    void 입력값_검증_입력에_음수가_포함되면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 입력값_검증_입력에_0이_포함되면_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("0,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 입력값_검증_연속_구분자_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 입력값_검증_시작지점에_구분자_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException(",1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 입력값_검증_끝에_구분자_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자_처리_쉼표로_구분() {
        assertSimpleTest(() -> run("1,2,3"));
    }

    @Test
    void 구분자_처리_콜론으로_구분() {
        assertSimpleTest(() -> run("1:2:3"));
    }

    @Test
    void 구분자_처리_쉼표와_콜론_혼합() {
        assertSimpleTest(() -> run("1,2:3"));
    }

    @Test
    void 구분자_처리_커스텀_구분자_세미콜론() {
        assertSimpleTest(() -> run("//;\\n1;2;3"));
    }

    @Test
    void 구분자_처리_커스텀_구분자_다른_문자() {
        assertSimpleTest(() -> run("//|\\n1|2|3"));
    }

    @Test
    void 구분자_처리_잘못된_커스텀_형식_구분자없음() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n1,2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자_처리_커스텀_형식인데_개행없음() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;1;2;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자_처리_커스텀_구분자_두_글자_이상_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;;\\n1;;2;;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자_처리_커스텀_구분자_중복_예외() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n//[\\n1;2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자_합산_빈_문자열은_0() {
        assertSimpleTest(() -> {
            run("");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    void 숫자_합산_단일_숫자() {
        assertSimpleTest(() -> {
            run("5");
            assertThat(output()).contains("결과 : 5");
        });
    }

    @Test
    void 숫자_합산_쉼표_구분자() {
        assertSimpleTest(() -> {
            run("1,2");
            assertThat(output()).contains("결과 : 3");
        });
    }

    @Test
    void 숫자_합산_쉼표_구분자_여러개() {
        assertSimpleTest(() -> {
            run("1,2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 숫자_합산_콜론_구분자() {
        assertSimpleTest(() -> {
            run("1:2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 숫자_합산_쉼표와_콜론_혼합() {
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 숫자_합산_커스텀_구분자() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
