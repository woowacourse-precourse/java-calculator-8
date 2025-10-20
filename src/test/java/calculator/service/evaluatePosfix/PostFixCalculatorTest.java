package calculator.service.evaluatePosfix;

import static calculator.service.evaluatePosfix.PostFixCalculator.evaluatePostfix;
import static calculator.service.evaluatePosfix.PostFixCalculator.infixToPostfix;
import static org.assertj.core.api.Assertions.assertThat;

import calculator.Application;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

public class PostFixCalculatorTest extends NsTest {
    @Override
    public void runMain() {
        Application.main(new String[]{});
    }

    @Test
    @DisplayName("중위식방식 입력을 후위식으로 처리하기위한 문자열을 더하기로바꾸는 테스트를 한다.")
    public void testInfixToPostFix() {
        String expression = "3+4+5";

        List<String> result = infixToPostfix(expression);
        List<String> expectedNumber=List.of("3","4","+","5","+");

        assertThat(result).isEqualTo(expectedNumber);
    }

    @Test
    @DisplayName("후위식연산으로 숫자문자를 숫자로바꾸고 더하기문자열을 더하기연산으로 테스트한다.")
    public void testEvaluatePostfix(){
        String expression = "3+4+5+7";
        List<String> postfix=List.of("3","4","+","5","+","7","+");
        int result = evaluatePostfix(postfix);

        assertThat(result).isEqualTo(19);
    }
}
