package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {
    /**
     * 입력 및 기능 요구사항 :
     * - 구분자와 양수로 구성된 문자열
     * - 사용자가 잘못된 값을 입력할 경우 IllegalArgumentException을 발생시킨 후 애플리케이션은 종료되어야 한다.
     *
     * 분명 구분자와 양수가로 구분된다고 했었는데
     * 테스트 코드에서 음수 부호가 나오면 -> 잘못된 코드
     * 입력값이 모두 0일 때도 잘못된 케이스
     *
     * 구분자를 양수(0~9)로 생성하지는 않을 것 - 그렇지 않으면 [구분자와 양수] 라는 표현에 문제 발생함

     * 1. 0이 첫번째 자리인지 (01, 001, 0001 등) -> 불가능한 케이스 : 자연수의 형식을 따르지 않음
     * 2. 0만 나온다든지 (0, 00, 000,,,) -> 0만 있으면 불가능, (0, 1, 2) 등 0이 있어도 합산 양수면 가능
     * 3. -1처럼 숫자로 변환될 수 있는데 음수로 인식되어 Illegal로 인식할 것인지
     * 4. -1 / -01 / 0.0001 등 소수, 음수, 0으로 시작하는 숫자 변환 모두 고려 필요
     * 5. 아예 빈 문자열 입력은 잘못된 입력 형식
     */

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

    /**********************************************************************************
     *                                 Final                                          *
     **********************************************************************************/

    /** 빈 문자열은 입력으로 들어올 수 없음 - 양수 혹은 문자로 이루어져 있음 */
//    @Test
//    void final_1_빈_문자열() {
//        /** 음수가 포함된 입력은 잘못된 형식 - IllegalArgumentException
//         *
//         * */
//
//        assertSimpleTest(() -> {
//            assertThatThrownBy(() -> runException(""))
//                    .isInstanceOf(IllegalArgumentException.class);
//        });
//    }

    @Test
    void final_2_기본_구분자() {
        /** 기본 구분자(, :)를 사용하여 문자열을 분리하고 합산 */

        assertSimpleTest(() -> {
            run("1,2:3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void final_3_커스텀_구분자_한글자() {
        /** 커스텀 구분자가 한 글자인 경우 정상적으로 추가되어 계산됨 */

        assertSimpleTest(() -> {
            run("//;\\n1;2;3");
            assertThat(output()).contains("결과 : 6");
        });
    }

    @Test
    void final_4_커스텀_구분자_여러글자() {
        /** 커스텀 구분자가 여러 글자인 경우에도 정상적으로 인식되어 계산됨 */

        assertSimpleTest(() -> {
            run("//;;\\n1;;2,3;;4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    void final_5_음수_입력() {
        /** 음수가 포함된 입력은 잘못된 형식 - IllegalArgumentException을 발생 */

        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("-1,2,3"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void final_6_제로_포함() {
        /**
         * 숫자 0이 포함되어도 다른 양수가 존재해 총합이 양수라면 정상 합산된다.
         * 단, 모든 값이 0일 경우 잘못된 형식으로 예외를 발생시켜야 한다.
         */
        assertSimpleTest(() -> {
            // 0이 포함되어 있지만 합이 양수 -> 정상
            run("0,1,2");
            assertThat(output()).contains("결과 : 3");

            // 모든 값이 0이면 잘못된 입력
            assertThatThrownBy(() -> runException("0,0,0"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void final_7_구분자만_존재() {
        /** 구분자만 존재하고 피연산자가 없는 경우는 잘못된 형식 - IllegalArgumentException */

        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("//;\\n;;;,"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void final_8_커스텀_및_기본_혼합() {
        /** 커스텀 구분자와 기본 구분자가 함께 사용된 경우에는 정상 합산 */

        assertSimpleTest(() -> {
            run("//@\\n1,2@3:4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    void final_9_소수_또는_비정상_입력() {
        /** 소수점이 포함된 값이나 비정상적인 입력은 형식 오류 - IllegalArgumentException */

        assertSimpleTest(() -> {
            assertThatThrownBy(() -> runException("1.5,2"))
                    .isInstanceOf(IllegalArgumentException.class);
        });
    }

    @Test
    void final_10_커스텀_음수부호_구분자() {
        /** 커스텀 구분자가 음수 부호일 시 정상 계산됨 */

        assertSimpleTest(() -> {
            run("//-\\n-1:2,-3,4");
            assertThat(output()).contains("결과 : 10");
        });
    }

    @Test
    void final_11_커스텀_소수점_구분자() {
        /** 커스텀 구분자가 소수점일 시 정상 계산됨 */

        assertSimpleTest(() -> {
            run("//.\\n1,2.5:4");
            assertThat(output()).contains("결과 : 12");
        });
    }
}
