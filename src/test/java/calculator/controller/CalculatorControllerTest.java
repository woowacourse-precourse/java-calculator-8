package calculator.controller;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import static org.assertj.core.api.Assertions.assertThat;

public class CalculatorControllerTest extends NsTest {

    @Override
    protected void runMain() {
        calculator.Application.main(new String[]{});
    }

    @Test
    void 정상적인_입력_흐름_테스트() {
        run("1,2:3");
        assertThat(output()).contains("결과 : 6");
    }
}