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
    // System.out.println(this.operands);
    int start = 0;

    // check custom delimiters
    if (this.input.charAt(0) == '/'  && this.input.charAt(1) == '/') {
      if (this.input.charAt(3) == '\\'  && this.input.charAt(4) == 'n')
        this.delimiter = this.delimiter + this.input.charAt(2);
        start = 5;
    }

    // basic delimiters: ",:"

    String[] tmp = this.input.substring(start).split("[" + this.delimiter + "]");
    for (String s : tmp) {
      if (!s.isEmpty()) {
        this.operands.add(s);
      }
    }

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
