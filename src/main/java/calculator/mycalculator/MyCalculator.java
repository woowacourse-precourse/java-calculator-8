package calculator.mycalculator;

import java.util.List;

public interface MyCalculator<T extends Number> {

  T sum(List<T> list);
}
