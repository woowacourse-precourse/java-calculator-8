package calculator;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

class ApplicationTest extends NsTest {

    @Test
    void 빈_문자열_입력_시_0반환(){
        int result = Calculator.add("");
        assertThat(result).isEqualTo(0);
    }

    @Test
    void 숫자만걸러내기(){
        String st = "//?\n1?2?3";
        String filter = Calculator.filterNumbers(st);
        assertThat(filter).isEqualTo("1?2?3");
    }

    @Test
    void 구분자_찾기(){

        // 커스텀 구분자일 경우
        String st = "//?\n1?2?3";
        String separator = Calculator.separator(st);
        assertThat(separator).isEqualTo("?");

        // 기본 구분자일 경우
        String st2 = "1,2:3";
        String separator2 = Calculator.separator(st2);
        assertThat(separator2).isEqualTo("[,:]");

    }

    @Test
    void 문자열_자르기() {

        // 시나리오 1: 기본 구분자 (쉼표와 콜론)
        String input1 = "1,2:3";
        String separator1 = "[,:]";
        int[] expected1 = {1, 2, 3};

        assertThat(Calculator.split(input1, separator1)).isEqualTo(expected1);


        // 시나리오 2: 커스텀 구분자 (이전 단계의 '?' 사용)
        String input2 = "1?2?3";
        String separator2 = "[?]";
        int[] expected2 = {1, 2, 3};

        assertThat(Calculator.split(input2, separator2)).isEqualTo(expected2);


        // 시나리오 3: 빈 문자열 필터링 검증
        String input3 = "1,,2:3";
        String separator3 = "[,:]";
        int[] expected3 = {1, 2, 3};

        assertThat(Calculator.split(input3, separator3)).isEqualTo(expected3);
    }

    @Test
    void 기본_구분자_사용() {
        assertSimpleTest(() -> {
            run("1:2,3");
            assertThat(output()).contains("결과 : 6");
        });
    }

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
}
