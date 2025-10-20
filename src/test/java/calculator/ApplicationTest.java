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
    void 커스텀_구분자_문자열_중간_삽입() {
        assertSimpleTest(() -> {
            run("1;2;//;\\n3;4;5");
            assertThat(output()).contains("결과 : 15");
        });
    }

    @Test
    void 여러_커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            run("//;\\n//.\\n1.2;3.4;5");
            assertThat(output()).contains("결과 : 15");
        });
    }

    @Test
    void 두_자리_이상_숫자_입력() {
        assertSimpleTest(() -> {
            run("12:3");
            assertThat(output()).contains("결과 : 15");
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
    void 존재하지_않는_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1;2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 숫자_사이_공백_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2, 3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_문자열_구분자_예외_테스트() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;;\\n1;;2;;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
