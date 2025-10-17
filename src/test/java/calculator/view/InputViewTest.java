package calculator.view;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class InputViewTest extends NsTest {

//    테스트 값 예시, "1,2" / "1,2,3" / "1,2:3"
    @Test
    void 정상입력() {
        assertThatThrownBy(() -> {
            run("1,2:3");
            assertThat(output()).contains("덧셈할 문자열을 입력해주세요.");
        });
    }

    @Test
    void 빈문자열입력() {
        assertSimpleTest(() -> run(""));
    }

//    MissionUtils 환경에서는 null 입력 자체가 불가능, 테스트 불가능
//    @Test
//    void null입력() {
//        assertSimpleTest(() ->
//                assertThatThrownBy(() -> runException((String)null))
//                        .isInstanceOf(IllegalArgumentException.class)
//        );
//    }

    @Override
    public void runMain() {
        calculator.Application.main(new String[]{});
    }
}
