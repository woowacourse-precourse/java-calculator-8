package calculator.mycalculator;

import java.util.List;

public class MyIntegerCalculator implements MyCalculator<Integer> {

  @Override
  public Integer sum(List<Integer> list) {
    int total = 0;
    for (Integer num : list) {
      total += num;
    }
    return total;
  }
}
