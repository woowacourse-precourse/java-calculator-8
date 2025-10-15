package calculator;

import java.util.List;

public class MyCalculator {

  public int sum(List<Integer> list) {
    int total = 0;
    for (Integer num : list) {
      total += num;
    }
    return total;
  }
}
