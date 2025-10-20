package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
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
    @DisplayName("빈 문자열이 입력되면 0을 반환한다")
    void return_zero() {
        assertSimpleTest(() -> {
            run("");
            assertThat(output()).contains("결과 : 0");
        });
    }

    @Test
    @DisplayName("커스텀 구분자와 , 또는 :가 함께 사용된 경우 모두 고려하여 분리된다")
    void custom_delimiter_test_1(){
        assertSimpleTest(() -> {
            run("//!\\n1!2,3:4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    @DisplayName(", 또는 : 구분자일 때 숫자가 아닌 문자가 포함된 경우 예외를 던진다")
    void exception_test_1(){
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> run("1,a"))
                    .isInstanceOf(IllegalArgumentException.class);

        });
    }

    @Test
    @DisplayName("커스텀 구분자일 때 숫자가 아닌 문자가 포함된 경우 예외를 던진다")
    void exception_test_2(){
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> run("//;\\n1;a;3"))
                    .isInstanceOf(IllegalArgumentException.class);

        });
    }

    @Test
    @DisplayName(", 또는 : 구분자가 연속으로 입력된 경우 예외를 던진다")
    void exception_test_3(){
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> run("1,2:,,3"))
                    .isInstanceOf(IllegalArgumentException.class);

        });
    }

    @Test
    @DisplayName("커스텀 문자 지정 시 '\n'이 누락된 경우 예외를 던진다")
    void exception_test_4(){
        assertSimpleTest(() -> {
            assertThatThrownBy(() -> run("//;1;2;3"))
                    .isInstanceOf(IllegalArgumentException.class);

        });
    }


    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}
