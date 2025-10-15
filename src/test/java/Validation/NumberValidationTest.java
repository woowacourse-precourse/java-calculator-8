package Validation;

import static camp.nextstep.edu.missionutils.test.Assertions.assertSimpleTest;
import static org.assertj.core.api.Assertions.assertThatThrownBy;

import java.util.Arrays;
import java.util.List;
import org.junit.jupiter.api.Test;

class NumberValidationTest {
    final NumberValidation numberValidation = new NumberValidation();

    @Test
    void 모두_양수_경우() {
        //given
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7, 8, 9);

        //when, then
        assertSimpleTest(() -> numberValidation.isAllPositive(numbers));
    }

    @Test
    void 음수_경우() {
        //given
        List<Integer> numbers = Arrays.asList(1, -2, 3, 4, 5, 6, 7, 8, 9);

        //when, then
        assertSimpleTest(() ->
                assertThatThrownBy(() -> numberValidation.isAllPositive(numbers))
                        .isInstanceOf(IllegalArgumentException.class));
    }
}