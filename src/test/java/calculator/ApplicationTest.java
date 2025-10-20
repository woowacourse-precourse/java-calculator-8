package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {

    /* 정상 동작 테스트 */

    // 구분자
    @Test
    void 구분자_쉼표() {
        assertSimpleTest(()->{
            run("1,23");
            assertThat(output()).contains("결과 : 24");
        });
    }

    @Test
    void 구분자_콜론() {
        assertSimpleTest(()->{
            run("12:3");
            assertThat(output()).contains("결과 : 15");
        }) ;
    }

    @Test
    void 구분자_혼용() {
        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    // 커스텀 구분자
    @Test
    void 커스텀_구분자() {
        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void 커스텀_구분자_구분자_가능() { // 구분자가 들어와도 가능!
        assertSimpleTest(()->{
            run("//,\\n1,23");
            assertThat(output()).contains("결과 : 24");
        });
    }

    // 빈 문자열
    @Test
    void 빈문자열() {
        assertSimpleTest(() -> {
            run("\n"); // 빈 문자열을 나타내기 위해
            assertThat(output()).contains("결과 : 0");
        });
    }

    /* 오류 동작 테스트 */

    @Test
    void 잘못된_구분자() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1|2,3:4"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_맞지않는_쌍() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n//;12;3 ")) // \n 누락
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_형식_오류() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//**\\n1**2**3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_구분자_없음() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//\\n1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_공백() {
        assertSimpleTest(()->
                assertThatThrownBy(()-> runException("// \\n123"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // 문자 섞임
    @Test
    void 구분자_숫자에_문자섞임() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1,2a:3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_숫자에_문자섞임() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n1;2a;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    // 음수
    @Test
    void 구분자_음수() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("-1,2,3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 커스텀_구분자_음수() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("//;\\n1;-2;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 문자에_공백_포함() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1    a:3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 공백만_입력() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("   "))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Test
    void 구분자_없음_공백() {
        assertSimpleTest(() ->
                assertThatThrownBy(() -> runException("1 2"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    } // 실제 테스트 실행 시 Application.main()을 실행시키는 역할을 함.
}
