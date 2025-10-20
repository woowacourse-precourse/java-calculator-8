package calculator.domain;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.Application;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.Arrays;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PlusCalculatorTest extends NsTest {

    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("간단한 더하기연산을 처리하는 테스트를 한다.")
    public void testCalculateSimplePlus() {
        String simple = "3,5:7";
        String replace = simple.replaceAll("[,:]", "+");
        String[] tokens = replace.split("\\+");
        int result = Arrays.stream(tokens)
                .mapToInt(Integer::parseInt)
                .sum();

        assertThat(result).isEqualTo(15);
    }

    @Test
    @DisplayName("구분자,소비자구분자,혼합된구분자를 계산기로 인식시키는 테스트를 한다.")
    public void testRealizeCalculateBetweenThreeStyles() {
        PlusCalculator plus = new PlusCalculator(",:", "//;\\n", ",://;\\n");
        String mixType = "3;5:7:3;5;1;\n1";
        String result = plus.realizeCalculatorBetweenThreeStyles(mixType);

        assertThat(result).isEqualTo("3+5+7+3+5+1+1");
    }


    @Test
    @DisplayName("사용자입력에 대한 문자열을 더하기로 바꾸는 테스트를 한다.")
    public void testChangeToPlusSign() {
        PlusCalculator plus = new PlusCalculator(",:", "//;\\n", ",://;\\n");

        String separator = "3,5,1:7";
        String customSeparator = "3;5;7:3;5;1;\n1";
        String mixType = "3,5,1:7;3;5;7:3;5;1;\n1";

        String plusSeparator = plus.changeToPlusSign(separator);
        String plusCustomSeparator = plus.changeToPlusSign(customSeparator);
        String plusMixType = plus.changeToPlusSign(mixType);

        assertThat(plusSeparator).isEqualTo("3+5+1+7");
        assertThat(plusCustomSeparator).isEqualTo("3+5+7+3+5+1+1");
        assertThat(plusMixType).isEqualTo("3+5+1+7+3+5+7+3+5+1+1");
    }
}