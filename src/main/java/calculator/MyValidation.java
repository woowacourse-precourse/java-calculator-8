package calculator;

import java.util.ArrayList;
import java.util.List;

public class MyValidation {

  public List<Long> validationAndReturn(String[] splitter) {
    List<Long> list = new ArrayList<>();
    try {
      for (String s : splitter) {
        long num = Long.parseLong(s);
        if (num < 0) {
          throw new IllegalArgumentException("음수는 불가능합니다.");
        }
        list.add(num);
      }
    } catch (NumberFormatException e) {
      throw new IllegalArgumentException("잘못된 입력입니다.");
    }
    return list;
  }
}
