package calculator.convertor;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

public class NumberParserTest extends NsTest {
    private NumberParser NumberParserTest(){
        return new NumberParser(null);
    }

    @Test
    void 올바르지않은_구분자(){
        NumberParser np = this.NumberParserTest();
        assertSimpleTest(() ->
                assertThatThrownBy(()->np.parser("1'1'2"))
        );
        assertSimpleTest(() ->
                assertThatThrownBy(()->np.parser("//T\\n1'1'1"))
        );
    }


    @Override
    protected void runMain() {}
}
