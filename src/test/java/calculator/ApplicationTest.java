package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {

//    @Test
//    void 기본_구분자_쉼표_콜론으로_계산() {
//        assertSimpleTest(() -> {
//            run("1,2:3");
//            assertThat(output()).contains("결과 : 6");
//        });
//    }
//
//    @Test
//    void 커스텀_구분자_사용() {
//        assertSimpleTest(() -> {
//            run("//;\n1;2;3");
//            assertThat(output()).contains("결과 : 6");
//        });
//    }
//
//    @Test
//    void 음수_입력시_예외_발생() {
//        assertSimpleTest(() ->
//                assertThatThrownBy(() -> runException("-1,2,3"))
//                        .isInstanceOf(IllegalArgumentException.class)
//        );
//    }

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }
}