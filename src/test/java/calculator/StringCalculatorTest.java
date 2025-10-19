package calculator;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;
import static org.assertj.core.api.AssertionsForClassTypes.assertThat;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

class StringCalculatorTest {

    StringCalculator stringCalculator;

    @BeforeEach
    void setUp() {
        stringCalculator = new StringCalculator();
    }

    @Test
    void 커스텀_구분자_사용() {
        assertSimpleTest(() -> {
            int result = stringCalculator.calculate("//;\\n1");
            assertThat(result).isEqualTo(1);
        });
    }

    @Test
    void 커스텀_구분자_미사용() {
        assertSimpleTest(() -> {
            int result = stringCalculator.calculate("1");
            assertThat(result).isEqualTo(1);
        });
    }
    
    @Test
    void 예외_테스트() {
        assertSimpleTest(
                () -> assertThatThrownBy(() -> stringCalculator.calculate("//;\\\n1;2;3"))
                        .isInstanceOf(IllegalArgumentException.class)
        );
    }
}