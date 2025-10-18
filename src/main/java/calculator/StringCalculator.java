package calculator;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/** Add calculator for String. */
public class StringCalculator {
  private String input;
  private String delimiter;
  private List<String> operands;
  private int result;

  public StringCalculator (String str) {
    this.input = str;
    this.delimiter = ",:";
    this.operands = new ArrayList<>();
  }

  int run() {
    // string add
    for (String s : this.operands) {
      result += Integer.parseInt(s);
    }

    // log
    System.out.println("     INPUT : \"" + this.input + "\"");
    System.out.println("     DELIM : \"" + this.delimiter + "\"");

    return this.result;
  }
}
