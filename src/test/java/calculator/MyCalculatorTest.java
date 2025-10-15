package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import calculator.mycalculator.MyIntegerCalculator;
import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MyIntegerCalculatorTest {


  @Test
  @DisplayName("계산기 작동 테스트")
  void sumTest() {
    List<Integer> testList = List.of(1, 2, 3, 4, 5);

    MyIntegerCalculator myCalculator = new MyIntegerCalculator();
    assertThat(myCalculator.sum(testList)).isEqualTo(15);
  }
}