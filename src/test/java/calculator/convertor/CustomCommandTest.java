package calculator.convertor;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

public class CustomCommandTest extends NsTest {

    private CustomCommand CustomCommandTest(){
        return new CustomCommand();
    }
    @Test
    void 소수점_구분자사용(){
        CustomCommand np = this.CustomCommandTest();
        assertSimpleTest(() ->
            assertThatThrownBy(()->np.findCommand("//.\\n1.1"))
        );
    }

    @Test
    void 커스텀_구분자_미입력(){
        CustomCommand np = this.CustomCommandTest();
        assertSimpleTest(() ->
            assertThatThrownBy(()->np.findCommand("//\\n1,1"))
        );
    }

    @Override
    protected void runMain() {

    }
}
