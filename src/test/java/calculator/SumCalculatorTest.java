package calculator;

import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

import java.util.Arrays;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;

class SumCalculatorTest {
    private final SumCalculator sumCalculator = new SumCalculator();

    @Test
    @DisplayName("정수 배열의 합을 구한다")
    void return_sum(){
        //given
        int[] arr = {1, 2, 3, 4, 5, 6};

        //when
        int result = sumCalculator.calcSum(arr);
        int expected = 1 + 2 + 3 + 4 + 5 + 6;

        //then
        assertThat(result).isEqualTo(expected);
    }

}