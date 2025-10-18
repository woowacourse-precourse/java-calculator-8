package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/** Add calculator for String. */
public class StringCalculator {
  private String input;
  private String delimeter;
  private List<String> operands;
  private int result;

  public StringCalculator (String str) {
    this.input = str;
    this.delimeter = ",:";
    this.operands = new ArrayList<>();
  }

  ArrayList<String> run() {
    // System.out.println(this.operands);

    // basic delimiters: ",:"
    String[] tmp = this.input.split("[" + this.delimeter + "]");
    for (String s : tmp) {
      if (!s.isEmpty()) {
        this.operands.add(s);
      }
    }

    return new ArrayList<>(this.operands);
  }
}
