package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.mycalculator.MyCalculator;
import calculator.mycalculator.MyIntegerCalculator;
import calculator.mycalculator.MyLongCalculator;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MyCalculatorTest {


  @Test
  @DisplayName("계산기 작동 테스트 Integer")
  void integerTest() {
    List<Integer> testList = List.of(1, 2, 3, 4, 5);

    MyCalculator<Integer> myCalculator = new MyIntegerCalculator();
    assertThat(myCalculator.sum(testList)).isEqualTo(15);
  }

  @Test
  @DisplayName("계산기 작동 테스트 Long")
  void longTest() {
    List<Long> testList = List.of(Integer.MAX_VALUE + 1L, Integer.MAX_VALUE + 1L);

    MyCalculator<Long> myCalculator = new MyLongCalculator();
    assertThat(myCalculator.sum(testList)).isEqualTo(4294967296L);
  }
}