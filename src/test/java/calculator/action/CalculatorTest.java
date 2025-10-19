package calculator.action;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import calculator.Application;
import camp.nextstep.edu.missionutils.test.NsTest;
import java.math.BigInteger;
import org.junit.jupiter.api.Test;

public class CalculatorTest extends NsTest {
    private Calculator CalculatroTest(){
        return new Calculator();
    }

    @Test
    void 음수입력(){
        Calculator c = this.CalculatroTest();
        BigInteger[] numbers = {
                new BigInteger("1"),
                new BigInteger("-1"),
        };
        assertSimpleTest(()->
            assertThatThrownBy(() -> c.cal(numbers))
                    .isInstanceOf(IllegalArgumentException.class)
        );
    }
    @Override
    protected void runMain() {}
}
