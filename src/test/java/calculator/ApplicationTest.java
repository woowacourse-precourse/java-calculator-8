package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Nested;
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

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Nested
    @DisplayName("성공 케이스")
    class SuccessTest{
        @Test
        void 빈_문자열이면_0_반환(){
            Calculator calculator = new Calculator();
            int sum = calculator.add("");
            assertThat(sum).isEqualTo(0);
        }

        @Test
        void 기본_구분자로_합_계산(){
            Calculator calculator = new Calculator();
            int sum = calculator.add("1,2:3");
            assertThat(sum).isEqualTo(6);
        }

        @Test
        void 커스텀_구분자_사용(){
            Calculator calculator = new Calculator();
            int sum = calculator.add("//;\\n1;2;3");
            assertThat(sum).isEqualTo(6);
        }
    }

    @Nested
    @DisplayName("실패 케이스")
    class FailureTest{
        @Test
        void 커스텀_구분자_형식_잘못됨(){
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;1;2;3"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 커스텀_구분자_길이_1_아님(){
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;;\\\\n1;2;3"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 구분자_사이_비어있는_값_존재(){
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 정수_아닌_문자_존재시(){
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,a"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }

        @Test
        void 음수_존재시(){
            assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2,-1"))
                    .isInstanceOf(IllegalArgumentException.class)
            );
        }

    }
}
