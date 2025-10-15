package calculator.mycalculator;

import java.util.List;

public class MyLongCalculator implements MyCalculator<Long> {

  @Override
  public Long sum(List<Long> list) {
    Long total = 0L;

    for (Long num : list) {
      total += num;
    }
    return total;
  }
}
