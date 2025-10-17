package calculator.domain;

import camp.nextstep.edu.missionutils.test.NsTest;
import org.junit.jupiter.api.Test;

import java.util.List;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThat;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

public class CalculatorTest {

    @Test
    void 숫자목록의_합을_계산한다() {
        Calculator calculator = new Calculator();
        int result = calculator.add(List.of(1, 2, 3));
        assertThat(result).isEqualTo(6);
    }

    @Test
    void 빈목록은_0을_반환한다() {
        Calculator calculator = new Calculator();
        int result = calculator.add(List.of());
        assertThat(result).isEqualTo(0);
    }

}
