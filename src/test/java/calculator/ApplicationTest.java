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
     * 그러면 0이 나올 수도 있는거 -> 0 처리
     *
     * 1. 0이 첫번째 자리인지 (01, 001, 0001 등) -> 자연수로 변환 가능하면 가능한 케이스
     * 2. 0만 나온다든지 (0, 00, 000,,,) -> 0은 가능한 케이스 :: 빈 문자열도 0으로 처리하는 만큼 0은 가능한 결과이기 때문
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
     **********************************************************************************/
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

    /**********************************************************************************
     *                                 Step 3                                         *
     **********************************************************************************/

    @Test
    void test3_1_기본_3개_구분자() {
        /** 기본 구분자(, :)와 세 번째 구분자(;)까지 총 3개를 사용하여 분할한다 */
        assertSimpleTest(() -> {
            String input = "1,2:3;4";
            List<String> divisors = List.of(",", ":", ";");
            String[] result = Application.split(input, divisors);
            assertThat(result).containsExactly("1", "2", "3", "4");
        });
    }

    @Test
    void test3_2_커스텀_3개_구분자() {
        /** 커스텀 구분자(;;, @, #) 3개를 사용하여 문자열을 분할한다 */
        assertSimpleTest(() -> {
            String input = "1;;2@3#4";
            List<String> divisors = List.of(";;", "@", "#");
            String[] result = Application.split(input, divisors);
            assertThat(result).containsExactly("1", "2", "3", "4");
        });
    }

    @Test
    void test3_3_소수_구분자_점포함() {
        /** 구분자에 .(dot)이 포함된 경우 소수를 자연수처럼 분할한다 */
        assertSimpleTest(() -> {
            String input = "1.2,3.14:5";
            List<String> divisors = List.of(",", ":", ".");
            String[] result = Application.split(input, divisors);
            // 점(.) 기준으로도 분리되므로 소수는 자연수처럼 쪼개짐
            assertThat(result).containsExactly("1", "2", "3", "14", "5");
        });
    }

    @Test
    void test3_4_점_구분자_중복문자열() {
        /** 여러 개의 점이 연속된 경우에도 정상적으로 분할된다 */
        assertSimpleTest(() -> {
            String input = "1...2,3.14";
            List<String> divisors = List.of(",", ":", ".");
            String[] result = Application.split(input, divisors);
            assertThat(result).containsExactly("1", "2", "3", "14");
        });
    }

    @Test
    void test3_5_점_구분자만_있는경우() {
        /** 구분자가 점(.) 하나만 주어졌을 때 모든 점을 기준으로 분할된다 */
        assertSimpleTest(() -> {
            String input = "1.2.3.4";
            List<String> divisors = List.of(".");
            String[] result = Application.split(input, divisors);
            assertThat(result).containsExactly("1", "2", "3", "4");
        });
    }

    @Test
    void test3_6_빈문자열_입력() {
        /** 빈 문자열을 입력하면 빈 배열을 반환한다 */
        assertSimpleTest(() -> {
            String input = "";
            List<String> divisors = List.of(",", ":", ".");
            String[] result = Application.split(input, divisors);
            assertThat(result).isEmpty();
        });
    }
}
