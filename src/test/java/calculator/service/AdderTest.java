package calculator.service;

import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;

class AdderTest {
    Adder adder = new Adder();

    @Test
    void 더하기_테스트() {
        assertSimpleTest(() -> {
            Long result = adder.addNumbers(Arrays.asList(1L, 2L, 3L));
            assertThat(result).isEqualTo(6L);
        });
    }
}