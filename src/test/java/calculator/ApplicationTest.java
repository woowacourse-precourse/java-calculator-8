package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static calculator.Application.getDivisors;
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

    /**
     * 분명 구분자와 양수로 구분된다고 했었는데
     * 테스트 코드에서 음수 부호가 나오면 -> 잘못된 코드
     * 그러면 0이 나올 수도 있는거 ->
     *
     * 1. 0이 첫번째 자리인지 (01, 001, 0001 등)
     * 2. 0만 나온다든지 (0) -> 잘못된 코드로 인식할 것인지 판단해야 함
     * 3. -1처럼 숫자로 변환될 수 있는데 음수로 인식되어 Illegal로 인식할 것인지
     * 4. -1 / -01 / 0.0001 등 소수, 음수, 0으로 시작하는 숫자 변환 모두 고려 필요
     */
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

    /**********************************************************************************
     *                                 Step 2                                         *
     *      *********************************************************************************/
    @Test
    void test2_1_기본_구분자() {
        /** 기본 구분자만 사용 시 쉼표와 콜론 반환 */
        assertSimpleTest(() -> {
            List<String> divisors = Application.getDivisors("1,2:3");
            assertThat(divisors).containsExactly(",", ":");
        });
    }

    @Test
    void test2_2_커스텀_구분자_한_글자() {
        /** 커스텀 구분자 한 글자 사용 시 추가됨 */
        assertSimpleTest(() -> {
            List<String> divisors = Application.getDivisors("//;\\n1;2;3");
            assertThat(divisors).contains(",", ":", ";");
        });
    }

    @Test
    void test_2_3_커스텀_구분자_여러글자() {
        /** 커스텀 구분자가 여러 글자인 경우 리스트에 추가됨 */
        assertSimpleTest(() -> {
            List<String> divisors = Application.getDivisors("//;;\\n1;;2;;3");
            assertThat(divisors).contains(",", ":", ";;");
        });
    }

    @Test
    void test2_4_커스텀_구분자_쉼표() {
        /** 커스텀 구분자가 기존 구분자(,)일 경우 중복 추가되지 않음 */
        assertSimpleTest(() -> {
            List<String> divisors = Application.getDivisors("//,\\n1,2,3");
            assertThat(divisors).containsExactly(",", ":");
        });
    }

    @Test
    void test2_5_커스텀_구분자_콜론() {
        /** 커스텀 구분자가 기존 구분자(:)일 경우 중복 추가되지 않음 */
        assertSimpleTest(() -> {
            List<String> divisors = Application.getDivisors("//:\\n1:2:3");
            assertThat(divisors).containsExactly(",", ":");
        });
    }

    @Test
    void test2_6_커스텀_구분자_비어있음() {
        /** 커스텀 구분자가 비어 있으면 추가되지 않음 */
        assertSimpleTest(() -> {
            List<String> divisors = Application.getDivisors("//\\n1,2,3");
            assertThat(divisors).containsExactly(",", ":");
        });
    }
}
