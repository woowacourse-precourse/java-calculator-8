package calculator;

import static org.assertj.core.api.Assertions.assertThat;

import java.util.List;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Test;

class MyCalculatorTest {


  @Test
  @DisplayName("계산기 작동 테스트")
  void sumTest() {
    List<Integer> testList = List.of(1000000000, 1000000000, 1000000000);

    MyCalculator myCalculator = new MyCalculator();
    assertThat(myCalculator.sum(testList)).isEqualTo(15);
  }
}