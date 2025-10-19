package calculator.mycalculator;

import java.util.List;

public class MyDoubleCalculator implements MyCalculator<Double> {

  @Override
  public Double sum(List<Double> list) {
    double total = 0;

    for (Double num : list) {
      total += num;
    }
    return total;
  }
}
