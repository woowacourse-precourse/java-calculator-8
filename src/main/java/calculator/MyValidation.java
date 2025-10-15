package calculator;

import java.util.ArrayList;
import java.util.List;

public class MyValidation {

  public List<Integer> validationAndReturn(String[] splitter) {
    List<Integer> list = new ArrayList<>();
    try {
      for (String s : splitter) {
        int num = Integer.parseInt(s);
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
